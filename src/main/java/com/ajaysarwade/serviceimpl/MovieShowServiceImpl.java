package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.*;
import com.ajaysarwade.repository.*;
import com.ajaysarwade.service.MovieShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieShowServiceImpl implements MovieShowService {

    private final MovieShowRepository movieShowRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final CinemaRepository cinemaRepository;
    private final CityRepository cityRepository;

    @Override
    public MovieShow createMovieShow(MovieShow movieShow) {
        Movie movie = movieRepository.findById(movieShow.getMovie().getId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Screen screen = screenRepository.findById(movieShow.getScreen().getId())
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        Cinema cinema = cinemaRepository.findById(movieShow.getCinema().getId())
                .orElseThrow(() -> new RuntimeException("Cinema not found"));

        City city = cityRepository.findById(movieShow.getCity().getId())
                .orElseThrow(() -> new RuntimeException("City not found"));

        movieShow.setMovie(movie);
        movieShow.setScreen(screen);
        movieShow.setCinema(cinema);
        movieShow.setCity(city);

        return movieShowRepository.save(movieShow);
    }


    @Override
    public List<MovieShow> createMovieShows(List<MovieShow> movieShows) {
        return movieShowRepository.saveAll(movieShows);
    }

    @Override
    public Map<LocalDate, List<ShowTime>> getShowTimesByMovieGroupedByDate(Long movieId) {
        List<MovieShow> shows = movieShowRepository.findByMovieId(movieId);

        return shows.stream().collect(Collectors.groupingBy(
                MovieShow::getShowDate,
                Collectors.mapping(show ->
                                new ShowTime(show.getShowDate(), show.getShowTime(), show.getId()),
                        Collectors.toList()
                )
        ));
    }

    @Override
    public List<MovieShow> getMovieShowsByMovieDateAndScreen(Long movieId, LocalDate showDate, Long screenId) {
        return movieShowRepository.findByMovieIdAndShowDateAndScreenId(movieId, showDate, screenId);
    }

    @Override
    public List<MovieShow> getAllShows() {
        return movieShowRepository.findAll();
    }
}
