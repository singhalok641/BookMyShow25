package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.SeatType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShowSeatType extends BaseModel{
    private Show show;
    private SeatType seatType;
    private double price;
}
