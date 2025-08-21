package com.ajaysarwade.controller;

import com.ajaysarwade.model.MovieShow;
import com.ajaysarwade.model.ShowTime;
import com.ajaysarwade.response.MovieShowResponse;
import com.ajaysarwade.service.MovieShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/movie-shows")
@RequiredArgsConstructor
public class MovieShowController {

    private final MovieShowService movieShowService;

    // ✅ Create single MovieShow and return MovieShowResponse
    @PostMapping(consumes = {"application/json", "application/json;charset=UTF-8"})
    public ResponseEntity<MovieShowResponse> createMovieShow(@RequestBody MovieShow movieShow) {
        MovieShow saved = movieShowService.createMovieShow(movieShow);

        MovieShowResponse response = new MovieShowResponse(
                saved.getId(),
                saved.getMovie().getId(),
                saved.getMovie().getTitle(),
                saved.getScreen().getId(),
                saved.getScreen().getScreenNumber(),
                saved.getCinema().getId(),
                saved.getCinema().getName(),
                saved.getCity().getId(),
                saved.getCity().getName(),
                saved.getShowDate(),
                saved.getShowTime(),
                saved.getSeatPrice()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ Get show times grouped by date
    @GetMapping("/movie/{movieId}/{date}")
    public Map<String, List<ShowTime>> getShowTimesGroupedByDate(@PathVariable Long movieId) {
        Map<LocalDate, List<ShowTime>> allShowTimes = movieShowService.getShowTimesByMovieGroupedByDate(movieId);

        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(5);

        return allShowTimes.entrySet().stream()
                .filter(entry -> !entry.getKey().isBefore(today) && !entry.getKey().isAfter(endDate))
                .collect(Collectors.toMap(
                        entry -> entry.getKey().toString(),
                        Map.Entry::getValue
                ));
    }

    // ✅ Get shows by movie, date, and screen
    @GetMapping("/movie/{movieId}/date/{showDate}/screen/{screenId}")
    public ResponseEntity<List<MovieShow>> getMovieShowsByMovieDateAndScreen(
            @PathVariable Long movieId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate showDate,
            @PathVariable Long screenId
    ) {
        List<MovieShow> shows = movieShowService.getMovieShowsByMovieDateAndScreen(movieId, showDate, screenId);
        return ResponseEntity.ok(shows);
    }

    // ✅ Create multiple MovieShows in bulk
    @PostMapping(value = "/bulk", consumes = {"application/json", "application/json;charset=UTF-8"})
    public ResponseEntity<List<MovieShow>> createMovieShows(@RequestBody List<MovieShow> movieShows) {
        List<MovieShow> saved = movieShowService.createMovieShows(movieShows);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<MovieShowResponse>> getAllShows() {
        List<MovieShow> shows = movieShowService.getAllShows();

        List<MovieShowResponse> response = shows.stream()
                .map(show -> new MovieShowResponse(
                        show.getId(),
                        show.getMovie() != null ? show.getMovie().getId() : (Long) null,
                        show.getMovie() != null ? show.getMovie().getTitle() : "Unknown Movie",
                        show.getScreen() != null ? show.getScreen().getId() : (Long) null,
                        show.getScreen() != null ? show.getScreen().getScreenNumber() : "Unknown Screen",
                        show.getCinema() != null ? show.getCinema().getId() : (Long) null,
                        show.getCinema() != null ? show.getCinema().getName() : "Unknown Cinema",
                        show.getCity() != null ? show.getCity().getId() : (Long) null,
                        show.getCity() != null ? show.getCity().getName() : "Unknown City",
                        show.getShowDate(),
                        show.getShowTime(),
                        show.getSeatPrice() != null ? show.getSeatPrice() : BigDecimal.valueOf(0.0)
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

}
