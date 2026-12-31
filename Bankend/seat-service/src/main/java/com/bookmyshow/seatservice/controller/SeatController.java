package com.bookmyshow.seatservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyshow.seatservice.dto.SeatRequest;
import com.bookmyshow.seatservice.dto.SeatResponse;
import com.bookmyshow.seatservice.service.SeatService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/seats")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @GetMapping("/show/{showId}")
    public List<SeatResponse> getSeats(@PathVariable Long showId){
        return  seatService.getSeats(showId);
    } 

    @PostMapping("/internal/hold")
    public ResponseEntity<Void> hold(@Valid @RequestBody SeatRequest request){
        seatService.holdSeats(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/internal/confirm")
    public ResponseEntity<Void> confirm(@Valid @RequestBody SeatRequest request){
        seatService.confrimSeats(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/internal/release")
    public ResponseEntity<Void> release(@Valid @RequestBody SeatRequest request){
        seatService.releaseSeats(request);
        return ResponseEntity.ok().build();
    } 
}
