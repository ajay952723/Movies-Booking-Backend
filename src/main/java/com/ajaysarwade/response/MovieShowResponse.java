package com.ajaysarwade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieShowResponse {

    private Long id;

    private Long movieId;
    private String movieTitle;

    private Long screenId;
    private String screenNumber;

    private Long cinemaId;
    private String cinemaName;

    private Long cityId;
    private String cityName;

    private LocalDate showDate;
    private LocalTime showTime;

    private BigDecimal seatPrice;
}
