package com.ajaysarwade.controller;

import com.ajaysarwade.model.Booking;
import com.ajaysarwade.repository.BookingSeatRepository;
import com.ajaysarwade.response.BookingResponse;
import com.ajaysarwade.service.BookingService;
import com.ajaysarwade.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final BookingSeatRepository bookingSeatRepository;
    private final SeatService seatService;

    @PostMapping("/book")
    public ResponseEntity<?> bookSeats(
            @RequestParam Long userId,
            @RequestParam Long movieShowId,
            @RequestBody List<String> seatNumbers) {

        List<Long> seatIds = seatService.findSeatIdsBySeatNumbersForShow(seatNumbers, movieShowId);

        return ResponseEntity.ok(bookingService.bookSeats(userId, movieShowId, seatIds));
    }

    @PutMapping("/{bookingId}/confirm")
    public ResponseEntity<?> confirmBooking(@PathVariable Long bookingId) {
        bookingService.confirmBooking(bookingId);
        return ResponseEntity.ok("Booking confirmed.");
    }


    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long bookingId) {
        try {
            Booking cancelledBooking = bookingService.cancelBookings(bookingId);
            return ResponseEntity.ok("Booking cancelled successfully.");
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }
    }


    @PutMapping("/{bookingId}/update-seat")
    public ResponseEntity<?> updateSeat(@PathVariable Long bookingId,
                                        @RequestParam Long oldSeatId,
                                        @RequestParam Long newSeatId) {
        bookingService.updateSeat(bookingId, oldSeatId, newSeatId);
        return ResponseEntity.ok("Seat updated.");
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<?> getBookingHistory(@PathVariable Long userId) {
        List<Booking> bookings = bookingService.getUserBookings(userId);

        List<Map<String, Object>> history = new ArrayList<>();

        for (Booking booking : bookings) {
            Map<String, Object> entry = new HashMap<>();
            entry.put("bookingId", booking.getId());
            entry.put("status", booking.getStatus());
            entry.put("bookedAt", booking.getBookedAt());
            entry.put("totalPrice", booking.getTotalPrice());

            var show = booking.getMovieShow();
            entry.put("movie", show.getMovie().getTitle());
            entry.put("showDate", show.getShowDate());
            entry.put("showTime", show.getShowTime());
            entry.put("cinema", show.getScreen().getCinema().getName());
            entry.put("screen", show.getScreen().getScreenNumber());

            List<String> seats = bookingSeatRepository.findByBookingId(booking.getId())
                    .stream()
                    .map(bs -> bs.getSeat().getSeatNumber())
                    .toList();

            entry.put("seats", seats);
            history.add(entry);
        }

        return ResponseEntity.ok(history);
    }

    @GetMapping("/all")
    public ResponseEntity<List<BookingResponse>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();

        List<BookingResponse> responseList = bookings.stream().map(booking -> {
            var show = booking.getMovieShow();
            var user = booking.getUser();

            List<String> seats = bookingSeatRepository.findByBookingId(booking.getId())
                    .stream()
                    .map(bs -> bs.getSeat().getSeatNumber())
                    .toList();

            return new BookingResponse(
                    booking.getId(),
                    booking.getStatus().toString(),
                    booking.getBookedAt(),
                    booking.getTotalPrice(),
                    show.getMovie().getId(),
                    show.getMovie().getTitle(),
                    show.getShowDate().toString(),
                    show.getShowTime().toString(),
                    show.getScreen().getCinema().getId(),
                    show.getScreen().getCinema().getName(),
                    show.getScreen().getId(),
                    show.getScreen().getScreenNumber(),
                    user.getId(),
                    user.getFirstName() + " " + user.getLastName(),
                    user.getEmail(),
                    user.getPhone(),
                    seats
            );
        }).toList();

        return ResponseEntity.ok(responseList);
    }





}
