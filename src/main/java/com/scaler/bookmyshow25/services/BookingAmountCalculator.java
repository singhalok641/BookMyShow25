package com.scaler.bookmyshow25.services;

import com.scaler.bookmyshow25.models.Show;
import com.scaler.bookmyshow25.models.ShowSeat;
import com.scaler.bookmyshow25.models.ShowSeatType;
import com.scaler.bookmyshow25.repositories.ShowSeatTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingAmountCalculator {
    private final ShowSeatTypeRepository showSeatTypeRepository;

    public BookingAmountCalculator(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }

    public double calculateBookingAmount(Show show, List<ShowSeat> showSeats) {
        double amount = 0.0;

        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShow(show);

        for (ShowSeat showSeat: showSeats) { // 10
            for (ShowSeatType showSeatType: showSeatTypes) { // 3
                if(showSeat.getSeat().getSeatType() == showSeatType.getSeatType()) {
                    amount += showSeatType.getPrice();
                    break;
                }
            }
        }

        return amount;
    }
}
