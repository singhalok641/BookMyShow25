package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.BookingStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Booking extends BaseModel{
    private String bookingNumber;
    private User user;
    private Show show;
    private List<ShowSeat> showSeats;
    private double amount;
    private List<Payment> payments;
    private BookingStatus bookingStatus;

}
