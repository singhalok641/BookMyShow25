package com.scaler.bookmyshow25.dtos;

public class CreateBookingResponseDto {
    private Long bookingId;
    private ResponseStatus responseStatus;

    public enum ResponseStatus {
        SUCCESS,
        FAILURE,
    }
}
