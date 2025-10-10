package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.ShowSeatStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShowSeat extends BaseModel{
    @ManyToOne
    private Show show;

    @ManyToOne
    private Seat seat;

    @Enumerated(EnumType.ORDINAL)
    private ShowSeatStatus showSeatStatus;
}

// We need to store the status of the Seat for every show
// And for every show the same seat might have a diff status


/*
 1                 1
ShowSeat  ------ Show -> M:1
 M                 1
Show -> X, Y, Z
Seat -> A1, A2, A3

XA1
XA2
XA3

XA1

   1           1
ShowSeat ---- Seat -> M:1
    M            1

XA1
YA1
ZA1
 */
