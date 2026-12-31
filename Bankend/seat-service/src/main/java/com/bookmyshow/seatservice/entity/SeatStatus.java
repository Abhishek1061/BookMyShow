package com.bookmyshow.seatservice.entity;

public enum SeatStatus {

    AVAILABLE,
    HELD, // THIS STATUS ONLY EXSIST in redis and will not be saved in DB.
    BOOKED
    
}
