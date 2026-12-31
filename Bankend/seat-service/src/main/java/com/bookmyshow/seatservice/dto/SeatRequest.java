package com.bookmyshow.seatservice.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatRequest {

    @NotNull(message = "Show ID is required")
    private Long showId;

    @NotEmpty(message = "Select at least one seat")
    @Size(max = 10, message = "You can select at most 10 seats at a time")
    private List<String> seatNumber;

    @NotNull(message = "userId is required")
    private Long userId;
    
}
