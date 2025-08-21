package com.ajaysarwade.service;

import com.ajaysarwade.model.Cinema;

import java.util.List;

public interface CinemaService {
    Cinema addCinemaToCity(Long cityId, Cinema cinema);
    List<Cinema> getCinemasByCityName(String cityName);
    Cinema updateCinema(Long id,Cinema cinema);
    void deleteCinema(Long id);

    List<Cinema> getCinemasByCityId(Long cityId);
}
