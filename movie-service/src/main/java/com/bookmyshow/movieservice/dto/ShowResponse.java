package com.bookmyshow.movieservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowResponse implements java.io.Serializable{
    private Long showId;
    private Long movieId;
    private  String movieTitle;
    private String genre;
    private String theatreName;
    private String city;
    private String theatreLocality;
    private String theatreAddress;
    private String showTime;
    private BigDecimal price;
}
