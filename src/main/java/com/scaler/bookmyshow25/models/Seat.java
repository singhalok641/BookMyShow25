package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.SeatType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends BaseModel{
    private int rowNum;
    private int colNum;
    private String number;

    @Enumerated(EnumType.ORDINAL)
    private SeatType seatType;
}
