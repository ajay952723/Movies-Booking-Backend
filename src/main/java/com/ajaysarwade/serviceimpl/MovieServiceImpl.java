package com.ajaysarwade.serviceimpl;


import com.ajaysarwade.exception.ResourceNotFoundException;
import com.ajaysarwade.model.Movie;
import com.ajaysarwade.model.MovieShow;
import com.ajaysarwade.model.ShowTime;
import com.ajaysarwade.repository.MovieRepository;
import com.ajaysarwade.repository.MovieShowRepository;
import com.ajaysarwade.request.CreateMovieRequest;
import com.ajaysarwade.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final MovieShowRepository movieShowRepository;

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));
    }

    @Override
    public Movie createMovie(CreateMovieRequest req) {
        Movie movie = new Movie();
        movie.setTitle(req.getTitle());
        movie.setDescription(req.getDescription());
        movie.setPosterUrl(req.getPosterUrl());
        movie.setBackdropUrl(req.getBackdropUrl());
        movie.setLanguage(req.getLanguage());
        movie.setGenre(req.getGenre());
        movie.setFormat(req.getFormat());
        movie.setTagline(req.getTagline());
        movie.setReleaseDate(LocalDate.parse(req.getReleaseDate()));
        movie.setRating(req.getRating());
        movie.setVoteCount(req.getVoteCount());
        movie.setDurationInMinutes(req.getDurationInMinutes());

        return movieRepository.save(movie);
    }

    @Override
    public void updateMovie(Long id, Movie updatedMovie) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));
        movie.setTitle(updatedMovie.getTitle());
        movie.setDescription(updatedMovie.getDescription());
        movie.setLanguage(updatedMovie.getLanguage());
        movie.setGenre(updatedMovie.getGenre());
        movie.setFormat(updatedMovie.getFormat());
        movie.setPosterUrl(updatedMovie.getPosterUrl());
        movie.setBackdropUrl(updatedMovie.getBackdropUrl());
        movie.setReleaseDate(updatedMovie.getReleaseDate());
        movie.setDurationInMinutes(updatedMovie.getDurationInMinutes());
        movie.setRating(updatedMovie.getRating());
        movie.setTagline(updatedMovie.getTagline());
        movie.setVoteCount(updatedMovie.getVoteCount());

        movieRepository.save(movie);
    }

    @Override
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + id));
        movieRepository.delete(movie);
    }


}
