package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.Cinema;
import com.ajaysarwade.model.Screen;
import com.ajaysarwade.repository.CinemaRepository;
import com.ajaysarwade.repository.ScreenRepository;
import com.ajaysarwade.service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenServiceImpl implements ScreenService {

    private final ScreenRepository screenRepository;
    private final CinemaRepository cinemaRepository;

    @Override
    public Screen addScreenCinema(Long cinemaId, Screen screen) {
        Cinema cinema = cinemaRepository.findById(cinemaId)
                .orElseThrow(() -> new RuntimeException("Cinema not found"));

        screen.setCinema(cinema);
        return screenRepository.save(screen);
    }

    @Override
    public List<Screen> getScreenByCinemaId(Long cinemaId) {
        return screenRepository.findByCinema_Id(cinemaId);
    }

    @Override
    public Screen updateScreen(Long id, Screen updatedScreen) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found with id: " + id));
        screen.setScreenNumber(updatedScreen.getScreenNumber());
        return screenRepository.save(screen);
    }

    @Override
    public void deleteScreen(Long id) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found with id: " + id));
        screenRepository.delete(screen);
    }

}
