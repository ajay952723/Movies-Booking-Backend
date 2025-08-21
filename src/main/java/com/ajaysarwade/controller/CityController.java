package com.ajaysarwade.controller;

import com.ajaysarwade.model.City;
import com.ajaysarwade.response.ApiResponse;
import com.ajaysarwade.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cities")
public class CityController {
    private final CityService cityService;

    @PostMapping("/addCity")
    public ResponseEntity<ApiResponse> addCity(@RequestBody City city){
        cityService.addCity(city);
        ApiResponse response = new ApiResponse();
        response.setMessage("Add A New City");
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<List<City>> getAllCities(){
        return ResponseEntity.ok( cityService.getAllCities());
    }

    @GetMapping("/{name}")
    public ResponseEntity<City> getCityByName(@PathVariable String name){
        return ResponseEntity.ok(cityService.getCityByName(name));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateCity(@PathVariable Long id,@RequestBody City city){
        cityService.updateCity(id,city);
        ApiResponse response = new ApiResponse();
        response.setMessage("City updated successfully");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteCity(@PathVariable Long id){
        cityService.deleteCity(id);
        ApiResponse response = new ApiResponse();
        response.setMessage("City Delete successfully");
        return ResponseEntity.ok(response);
    }

}
