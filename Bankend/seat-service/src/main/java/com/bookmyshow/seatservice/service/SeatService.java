package com.bookmyshow.seatservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.bookmyshow.seatservice.dto.SeatResponse;
import com.bookmyshow.seatservice.entity.Seat;
import com.bookmyshow.seatservice.entity.SeatStatus;
import com.bookmyshow.seatservice.exception.ApiException;
import com.bookmyshow.seatservice.repository.SeatRepository;

import io.micrometer.core.ipc.http.HttpSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class SeatService {
    
    private final SeatRepository seatRepository;
    private final SeatLockService seatLockService;

    public List<SeatResponse> getSeats(Long showId){
        List<Seat> seats = seatRepository.findByShowIdOrderByIdAsc(showId);

        if(seats.isEmpty()){
            throw new ApiException(HttpStatus.NOT_FOUND, "No seat for show: " + showId);
        }

        List<String> keys = seats.stream().map(s -> seatLockService.key(showId, s.getSeatNumber())).toList();
        List<String> owners = seatLockService.owners(keys);

        List<SeatResponse> result = new ArrayList<>();

        for(int i=0 ; i<seats.size() ; i++){
            Seat seat =  seats.get(i);
            SeatStatus status =  seat.getStatus() == SeatStatus.BOOKED ? SeatStatus.BOOKED 
                    : (owners != null && owners.get(i) != null ? SeatStatus.HELD : SeatStatus.AVAILABLE); 

            result.add(new SeatResponse(seat.getSeatNumber(), status));
        }

        return result;
        
    }
}
