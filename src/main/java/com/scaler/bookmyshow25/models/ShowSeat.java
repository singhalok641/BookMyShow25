package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.ShowSeatStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShowSeat extends BaseModel{
    private Show show;
    private Seat seat;
    private ShowSeatStatus showSeatStatus;
}

// We need to store the status of the Seat for every show
// And for every show the same seat might have a diff status

