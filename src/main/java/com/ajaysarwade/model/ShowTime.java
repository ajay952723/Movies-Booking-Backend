package com.ajaysarwade.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Data
@AllArgsConstructor
public class ShowTime {
    private String time; // ISO_LOCAL_DATE_TIME, e.g., "2025-08-05T21:00:00"
    private Long showId;

    public ShowTime(LocalDate showDate, LocalTime showTime, Long showId) {
        this.time = showDate.atTime(showTime)
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        this.showId = showId;
    }
}
