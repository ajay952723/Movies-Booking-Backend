package com.ajaysarwade.repository;

import com.ajaysarwade.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen,Long> {
    List<Screen> findByCinema_Id(Long cinemaId);
}
