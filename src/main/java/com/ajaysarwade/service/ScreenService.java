package com.ajaysarwade.service;

import com.ajaysarwade.model.Screen;

import java.util.List;

public interface ScreenService {
    Screen addScreenCinema(Long cinemaId, Screen screen);
    List<Screen> getScreenByCinemaId(Long cinemaId);
    Screen updateScreen(Long id, Screen screen);
    void deleteScreen(Long id);

}
