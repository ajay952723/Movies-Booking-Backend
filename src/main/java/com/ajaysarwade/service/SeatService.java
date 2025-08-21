package com.ajaysarwade.service;

import com.ajaysarwade.model.Seat;

import java.util.List;

public interface SeatService {

    List<Seat> createSeatForScreen(Long screenId, List<String> seatNumbers);
    List<Seat> getSeatsByScreen(Long screenId);
    List<Long> findSeatIdsBySeatNumbersForShow(List<String> seatNumbers, Long movieShowId);

}
