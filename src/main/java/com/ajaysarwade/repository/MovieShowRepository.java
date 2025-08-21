package com.ajaysarwade.repository;

import com.ajaysarwade.model.MovieShow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public interface MovieShowRepository  extends JpaRepository<MovieShow,Long > {

    List<MovieShow> findByMovieId(Long movieId);
    List<MovieShow> findByMovieIdAndShowDateAndScreenId(Long movieId, LocalDate showDate, Long screenId);

    @Query("SELECT ms FROM MovieShow ms " +
            "WHERE ms.showDate > :currentDate " +
            "OR (ms.showDate = :currentDate AND ms.showTime >= :currentTime)")
    List<MovieShow> findActiveShows(@Param("currentDate") LocalDate currentDate,
                                    @Param("currentTime") LocalTime currentTime);


}
