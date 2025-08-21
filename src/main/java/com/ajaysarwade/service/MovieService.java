package com.ajaysarwade.service;

import com.ajaysarwade.model.Movie;
import com.ajaysarwade.model.ShowTime;
import com.ajaysarwade.request.CreateMovieRequest;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface MovieService {

    List<Movie> getAllMovies();
    Movie getMovieById(Long id);
    Movie createMovie(CreateMovieRequest req);
    void  updateMovie(Long id , Movie updatedMovie);
    void deleteMovie(Long id);



}
