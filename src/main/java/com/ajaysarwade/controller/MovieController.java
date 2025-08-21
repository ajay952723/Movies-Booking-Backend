package com.ajaysarwade.controller;

import com.ajaysarwade.model.Movie;
import com.ajaysarwade.request.CreateMovieRequest;
import com.ajaysarwade.response.ApiResponse;
import com.ajaysarwade.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    // Get all movies
    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        List<Movie> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }

    // Get movie by ID
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        Movie movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createMovie(@RequestBody CreateMovieRequest req) {
        Movie savedMovie = movieService.createMovie(req);

        ApiResponse response = new ApiResponse();
        response.setMessage("Movie '" + savedMovie.getTitle() + "' created successfully with ID: " + savedMovie.getId());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateMovie(@PathVariable Long id, @RequestBody Movie updatedMovie){
        movieService.updateMovie(id,updatedMovie);
        ApiResponse response = new ApiResponse();
        response.setMessage("Movies Update Successful");
        return  ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteMovie(@PathVariable Long id){
        movieService.deleteMovie(id);
        ApiResponse response = new ApiResponse();
        response.setMessage("Movies Delete");
        return ResponseEntity.ok(response);
    }

}
