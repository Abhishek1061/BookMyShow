package com.bookmyshow.bookingservice.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String userEmail;

    private Long showId;

    private String showTime;

    private String movieTitle;

    private String theatreName;

    private String seats;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private String paymentOrderId;

    private String paymentId;

    private String failureReason;

    private LocalDateTime createdAt;

    @PrePersist
    void onCreated(){
        this.createdAt = LocalDateTime.now();
    }

    
}
