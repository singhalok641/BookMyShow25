package com.scaler.bookmyshow25.repositories;

import com.scaler.bookmyshow25.models.Show;
import com.scaler.bookmyshow25.models.ShowSeatType;
import com.scaler.bookmyshow25.models.enums.SeatType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatTypeRepository extends JpaRepository<ShowSeatType, Long> {
    List<ShowSeatType> findAllByShow(Show show);
}
