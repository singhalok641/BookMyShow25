package com.scaler.bookmyshow25.repositories;

import com.scaler.bookmyshow25.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
