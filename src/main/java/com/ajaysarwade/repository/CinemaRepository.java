package com.ajaysarwade.repository;

import com.ajaysarwade.model.Cinema;
import com.ajaysarwade.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CinemaRepository extends JpaRepository<Cinema,Long> {
    List<Cinema> findByCity_NameIgnoreCase(String cityName);

    List<Cinema> findByCity(City city);
}
