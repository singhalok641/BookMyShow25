package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.SeatType;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends BaseModel{
    private int row;
    private int col;
    private String number;
    private SeatType seatType;
}
