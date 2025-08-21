package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.City;
import com.ajaysarwade.repository.CityRepository;
import com.ajaysarwade.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public City addCity(City city) {
        return cityRepository.save(city);
    }

    @Override
    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    @Override
    public City getCityByName(String name) {
        return cityRepository.findByNameIgnoreCase(name).orElseThrow(()-> new RuntimeException("City Not Found: " + name));
    }

    @Override
    public City updateCity(Long id, City city) {

        City city1 = cityRepository.findById(id).orElseThrow(()-> new
                RuntimeException("City Is not Found With This is " + id));
        city1.setName(city.getName());
        return cityRepository.save(city1);

    }

    @Override
    public void deleteCity(Long id) {
        City city =cityRepository.findById(id).orElseThrow(()-> new
                RuntimeException("City Is not Found With This is " + id));
         cityRepository.delete(city);

    }
}
