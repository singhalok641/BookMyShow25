package com.scaler.bookmyshow25.services;

import com.scaler.bookmyshow25.models.Booking;
import com.scaler.bookmyshow25.repositories.BookingRepository;

import java.util.List;

public class BookingService {

    BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Long userId, List<Long> showSeatIds, Long showId) {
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

        Booking booking = new Booking();
        bookingRepository.save(booking);

        return null;
    }
}
