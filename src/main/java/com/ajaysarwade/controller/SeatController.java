package com.ajaysarwade.controller;

import com.ajaysarwade.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    @PostMapping("/create/{screenId}")
    public ResponseEntity<?> createSeats(@PathVariable Long screenId, @RequestBody List<String> seatNumbers) {
        return ResponseEntity.ok(seatService.createSeatForScreen(screenId, seatNumbers));
    }

    @GetMapping("/screen/{screenId}")
    public ResponseEntity<?> getSeats(@PathVariable Long screenId) {
        return ResponseEntity.ok(seatService.getSeatsByScreen(screenId));
    }
}
