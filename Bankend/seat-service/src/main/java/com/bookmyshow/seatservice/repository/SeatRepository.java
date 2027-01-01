package com.bookmyshow.seatservice.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.seatservice.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByShowIdOrderByIdAsc(Long showId);

    List<Seat> findByShowIdAndSeatNumberIn(Long showId, Collection<String> seatNumbers);
    
}
