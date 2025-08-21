package com.ajaysarwade.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private String status;
    private LocalDateTime bookedAt;
    private BigDecimal totalPrice;

    // Movie show details
    private Long movieId;
    private String movieTitle;
    private String showDate;
    private String showTime;
    private Long cinemaId;
    private String cinemaName;
    private Long screenId;
    private String screenNumber;

    // User details
    private Long userId;
    private String userName;
    private String email;
    private String phone;

    // Seats
    private List<String> seats;
}
