package com.scaler.bookmyshow25.controllers;

import com.scaler.bookmyshow25.dtos.CreateBookingRequestDto;
import com.scaler.bookmyshow25.dtos.CreateBookingResponseDto;
import com.scaler.bookmyshow25.dtos.ResponseStatus;
import com.scaler.bookmyshow25.models.Booking;
import com.scaler.bookmyshow25.services.BookingService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Controller
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public CreateBookingResponseDto createBooking(CreateBookingRequestDto requestDto) {
        CreateBookingResponseDto responseDto = new CreateBookingResponseDto();

        try {
            Booking booking = bookingService.createBooking(
                    requestDto.getUserId(),
                    requestDto.getShowSeatIds(),
                    requestDto.getShowId()
            );
            responseDto.setBookingId(booking.getId());
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }

        return responseDto;
    }
}
