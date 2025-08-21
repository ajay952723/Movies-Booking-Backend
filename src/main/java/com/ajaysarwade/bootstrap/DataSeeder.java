package com.ajaysarwade.bootstrap;

import com.ajaysarwade.model.Cinema;
import com.ajaysarwade.model.City;
import com.ajaysarwade.model.Screen;
import com.ajaysarwade.repository.CityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private CityRepository cityRepository;

    @Override
    public void run(String... args) {
        // Check if data already exists
        if (cityRepository.count() > 0) {
            System.out.println("Data already seeded. Skipping...");
            return;
        }

        // List of 10 Indian cities
        List<String> cityNames = List.of(
                "Pune", "Mumbai", "Delhi", "Bangalore", "Hyderabad",
                "Chennai", "Ahmedabad", "Kolkata", "Jaipur", "Chandigarh"
        );

        for (String cityName : cityNames) {
            City city = new City();
            city.setName(cityName);

            List<Cinema> cinemas = new ArrayList<>();
            for (int i = 1; i <= 3; i++) {
                Cinema cinema = new Cinema();
                cinema.setName("Cinema " + i + " - " + cityName);
                cinema.setAddress("Area " + i + ", " + cityName);
                cinema.setCity(city);

                List<Screen> screens = new ArrayList<>();
                for (int j = 1; j <= 3; j++) {
                    Screen screen = new Screen();
                    screen.setScreenNumber("Screen " + j);
                    screen.setCinema(cinema);
                    screens.add(screen);
                }

                cinema.setScreens(screens);
                cinemas.add(cinema);
            }

            city.setCinemas(cinemas);
            cityRepository.save(city);
        }

        System.out.println("Data seeding complete.");
    }
}
