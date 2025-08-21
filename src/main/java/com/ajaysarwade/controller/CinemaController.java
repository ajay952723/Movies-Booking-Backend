package com.ajaysarwade.controller;

import com.ajaysarwade.model.Cinema;
import com.ajaysarwade.response.ApiResponse;
import com.ajaysarwade.service.CinemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cinema")
public class CinemaController {

    private final CinemaService cinemaService;

    @PostMapping("/{cityId}")
    public ResponseEntity<ApiResponse> addCinemaToCity(@PathVariable Long cityId, @RequestBody Cinema cinema){
        cinemaService.addCinemaToCity(cityId,cinema);
        ApiResponse response = new ApiResponse();
        response.setMessage("Add Cinema ");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/city/{cityName}")
    public ResponseEntity<List<Cinema>> getCinemasByCity(@PathVariable String cityName) {
        return ResponseEntity.ok(cinemaService.getCinemasByCityName(cityName));
    }

    @GetMapping("/city/id/{cityId}")
    public ResponseEntity<List<Cinema>> getCinemasByCityId(@PathVariable Long cityId) {
        return ResponseEntity.ok(cinemaService.getCinemasByCityId(cityId));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateCinema(@PathVariable Long id, @RequestBody Cinema cinema) {
        cinemaService.updateCinema(id, cinema);
        ApiResponse response = new ApiResponse();
        response.setMessage("Cinema updated successfully");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteCinema(@PathVariable Long id) {
        cinemaService.deleteCinema(id);
        ApiResponse response = new ApiResponse();
        response.setMessage("Cinema deleted successfully");
        return ResponseEntity.ok(response);
    }
}
