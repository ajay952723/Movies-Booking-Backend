package com.ajaysarwade.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderSummary {

    private String movieTitle;
    private String language;
    private String cinemaName;
    private String screenName;
    private String ticketType;
    private List<String> seatNumbers;
    private LocalDate showDate;
    private LocalTime showTime;
    private BigDecimal ticketPriceTotal;
    private BigDecimal convenienceFee;
    private BigDecimal cgst;
    private BigDecimal sgst;
    private BigDecimal totalAmountPayable;
}