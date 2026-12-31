package com.bookmyshow.seatservice.service;

import java.util.List;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Distributed seat lock using Redis
 * 
 * Key = seat:lock:{showId}:{seatNumber}
 * value =  userId
 * TTL =  5 minutes
 * 
 * SeatLockService
*/
@Service
@Slf4j
@RequiredArgsConstructor
public class SeatLockService {

    private final StringRedisTemplate template;

    public String key(Long showId, String seatNumber){
        return "seat:lock:"+showId+":"+seatNumber;
    }

    public List<String> owners(List<String> keys){
        return template.opsForValue().multiGet(keys);
    }  
}
