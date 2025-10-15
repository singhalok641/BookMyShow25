package com.scaler.bookmyshow25.services;

import com.scaler.bookmyshow25.exceptions.ShowNotFoundException;
import com.scaler.bookmyshow25.exceptions.UserNotFoundException;
import com.scaler.bookmyshow25.models.Booking;
import com.scaler.bookmyshow25.models.Show;
import com.scaler.bookmyshow25.models.ShowSeat;
import com.scaler.bookmyshow25.models.User;
import com.scaler.bookmyshow25.models.enums.BookingStatus;
import com.scaler.bookmyshow25.models.enums.ShowSeatStatus;
import com.scaler.bookmyshow25.repositories.BookingRepository;
import com.scaler.bookmyshow25.repositories.ShowRepository;
import com.scaler.bookmyshow25.repositories.ShowSeatRepository;
import com.scaler.bookmyshow25.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final BookingAmountCalculator bookingAmountCalculator;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          ShowRepository showRepository,
                          ShowSeatRepository showSeatRepository,
                          BookingAmountCalculator bookingAmountCalculator) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.bookingAmountCalculator = bookingAmountCalculator;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Booking createBooking(Long userId, List<Long> showSeatIds, Long showId) throws UserNotFoundException, ShowNotFoundException {
        /*
        1. Get the user with the given userId
        2. Get the show with the given showId
        3. Get the list if show seats with the given id's
        --------- TAKE A LOCK ------------
        4. Check if all the seats are available or not
        5. if not, throw an exception
        6. If yes, mark the status of all the seats as BLOCKED
        7. Persist the changes in the DB
        --------- RELEASE THE LOCK
        8. Create a booking with PENDING status [save the Booking in DB]
        9. Return the Booking object
         */

        // 1. Get the user with the given userId
        Optional<User> userOptional = userRepository.findById(userId);

        if(userOptional.isEmpty()) {
            throw new UserNotFoundException("User with id: " + userId + " not found");
        }
        User user = userOptional.get();

        // 2. Get the show with the given showId
        Optional<Show> showOptional = showRepository.findById(showId);

        if(showOptional.isEmpty()) {
            throw new ShowNotFoundException("Show with id: " + showId + " not found");
        }

        Show show = showOptional.get();


        // 3. Get all the list of showSeats using the given showSeatIds

        // select * from showseats where showSeatIds in (123, 234, 456, 678);
        List<ShowSeat> showSeats =  showSeatRepository.findAllById(showSeatIds);

        if(showSeats.size() != showSeatIds.size()) {
            throw new RuntimeException("Some or all the seat ids are not valid");
        }

        // 4. Check if all the seats are available or not
        // 5. If not, throw exception
        for(ShowSeat showSeat: showSeats) {
            if(showSeat.getShowSeatStatus() != ShowSeatStatus.AVAILABLE){
                throw new RuntimeException("Show seat with id: " + showSeat.getId() + " is not available");
            }
        }

        // 6. If yes, mark the status of all the seats as BLOCKED
        for (ShowSeat showSeat: showSeats) {
            showSeat.setShowSeatStatus(ShowSeatStatus.BLOCKED);
            // 7. Save the changes in the DB

            // save is an upsert(update + insert) operation
            showSeatRepository.save(showSeat);
        }

        // 8. Create a booking with status as PENDING[save obj in DB]
        Booking booking = new Booking();
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setCreatedAt(new Date());
        booking.setUser(user);
        booking.setBookingNumber(UUID.randomUUID().toString());
        booking.setShow(show);
        booking.setShowSeats(showSeats);
        booking.setAmount(bookingAmountCalculator.calculateBookingAmount(show, showSeats));

        return bookingRepository.save(booking);
    }
}
