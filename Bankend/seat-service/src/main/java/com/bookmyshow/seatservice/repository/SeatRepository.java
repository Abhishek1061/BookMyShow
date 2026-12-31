package com.bookmyshow.seatservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.seatservice.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    
}
