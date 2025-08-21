package com.ajaysarwade.controller;

import com.ajaysarwade.model.Screen;
import com.ajaysarwade.service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screen")
@RequiredArgsConstructor
public class ScreenController {

    private final ScreenService screenService;

    @PostMapping("/cinema/{cinemaId}")
    public ResponseEntity<Screen> addScreenToCinema(@PathVariable Long cinemaId, @RequestBody Screen screen) {
        return new ResponseEntity<>(screenService.addScreenCinema(cinemaId,screen), HttpStatus.CREATED);
    }

    @GetMapping("/cinema/{cinemaId}")
    public ResponseEntity<List<Screen>> getScreensByCinema(@PathVariable Long cinemaId) {
        return ResponseEntity.ok(screenService.getScreenByCinemaId(cinemaId));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Screen> updateScreen(@PathVariable Long id, @RequestBody Screen screen) {
        return ResponseEntity.ok(screenService.updateScreen(id, screen));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteScreen(@PathVariable Long id) {
        screenService.deleteScreen(id);
        return ResponseEntity.ok("Screen deleted successfully");
    }


}
