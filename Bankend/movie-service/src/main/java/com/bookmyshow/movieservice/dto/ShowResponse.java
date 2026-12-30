package com.bookmyshow.movieservice.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {

    private Long showId;
    private Long movieId;
    private String movieTitle;
    private String genre;
    private String theatreName;
    private String city;
    private String theatreLocality;
    private String theatreAddress;
    private String showTime;
    private BigDecimal price;

    
}
