package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.Cinema;
import com.ajaysarwade.model.City;
import com.ajaysarwade.repository.CinemaRepository;
import com.ajaysarwade.repository.CityRepository;
import com.ajaysarwade.service.CinemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CinemaServiceImpl implements CinemaService{

    private final CinemaRepository cinemaRepository;
    private final CityRepository cityRepository;



    @Override
    public Cinema addCinemaToCity(Long cityId, Cinema cinema) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new RuntimeException("City not found "));
        cinema.setCity(city);
        return cinemaRepository.save(cinema);
    }

    @Override
    public List<Cinema> getCinemasByCityName(String cityName) {
        return cinemaRepository.findByCity_NameIgnoreCase(cityName);
    }

    @Override
    public Cinema updateCinema(Long id, Cinema updatedCinema) {
        Cinema cinema = cinemaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinema not found with id: " + id));
        cinema.setName(updatedCinema.getName());
        cinema.setAddress(updatedCinema.getAddress());
        return cinemaRepository.save(cinema);
    }

    @Override
    public void deleteCinema(Long id) {
        Cinema cinema = cinemaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinema not found with id: " + id));
        cinemaRepository.delete(cinema);
    }

    @Override
    public List<Cinema> getCinemasByCityId(Long cityId) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new RuntimeException("City not found"));
        return cinemaRepository.findByCity(city);
    }
}
