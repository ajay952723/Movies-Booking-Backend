package com.ajaysarwade.service;

import com.ajaysarwade.model.MovieShow;
import com.ajaysarwade.model.ShowTime;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface MovieShowService {

    MovieShow createMovieShow(MovieShow movieShow);
    Map<LocalDate, List<ShowTime>> getShowTimesByMovieGroupedByDate(Long movieId);
    List<MovieShow> createMovieShows(List<MovieShow> movieShows);
    List<MovieShow> getMovieShowsByMovieDateAndScreen(Long movieId, LocalDate showDate, Long screenId);
    List<MovieShow> getAllShows();

}
