package com.ajaysarwade.service;

import com.ajaysarwade.model.City;

import java.util.List;

public interface CityService {

    City addCity(City city);
    List<City> getAllCities();
    City getCityByName(String name);
    City updateCity(Long id,City city);
    void deleteCity(Long id);
}
