package com.scaler.bookmyshow25.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class CreateBookingRequestDto {
    private Long userId;
    private Long showId; // Can be skipped because we can find it out from showSeatIds
    private List<Long> showSeatIds;
}
