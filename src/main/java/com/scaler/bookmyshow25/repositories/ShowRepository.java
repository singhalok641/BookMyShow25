package com.scaler.bookmyshow25.repositories;

import com.scaler.bookmyshow25.models.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
}
