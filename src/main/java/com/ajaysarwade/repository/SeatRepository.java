package com.ajaysarwade.repository;

import com.ajaysarwade.model.Screen;
import com.ajaysarwade.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SeatRepository extends JpaRepository<Seat,Long> {

    List<Seat> findByScreenId(Long screenId);
    List<Seat> findBySeatNumberIn(List<String> seatNumbers);

    @Query("SELECT s FROM Seat s WHERE s.seatNumber IN :seatNumbers AND s.screen.id = :screenId")
    List<Seat> findBySeatNumbersAndScreenId(List<String> seatNumbers, Long screenId);

    List<Seat> findBySeatNumberInAndScreen(List<String> seatNumbers, Screen screen);

    @Query("SELECT ms.screen FROM MovieShow ms WHERE ms.id = :movieShowId")
    Optional<Screen> findScreenByMovieShowId(Long movieShowId);


}
