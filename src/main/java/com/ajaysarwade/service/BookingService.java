package com.ajaysarwade.service;

import com.ajaysarwade.model.Booking;

import java.util.List;

public interface BookingService {

    Booking bookSeats(Long userId, Long movieShowId, List<Long> seatIds);

    Booking cancelBookings(Long bookingId);

    Booking confirmBooking(Long bookingId);

    Booking updateSeat(Long bookingId, Long oldSeatId, Long newSeatId);

    List<Booking> getUserBookings(Long userId);

    List<Booking> getAllBookings();




}
