package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.SeatType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Seat extends BaseModel{
    private int row;
    private int col;
    private String number;
    private SeatType seatType;
}
