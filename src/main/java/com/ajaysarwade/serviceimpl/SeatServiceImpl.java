package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.Screen;
import com.ajaysarwade.model.Seat;
import com.ajaysarwade.repository.ScreenRepository;
import com.ajaysarwade.repository.SeatRepository;
import com.ajaysarwade.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatServiceImpl implements SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;


    @Override
    public List<Seat> createSeatForScreen(Long screenId, List<String> seatNumbers) {

        Screen screen = screenRepository.findById(screenId).
                orElseThrow(()-> new RuntimeException("Screen Not Found"));

        List<Seat> seats = seatNumbers.stream().map(number -> {
            Seat seat = new Seat();
            seat.setSeatNumber(number);
            seat.setScreen(screen);
            return seat;
        }).collect(Collectors.toList());
        
        return seatRepository.saveAll(seats);
    }

    @Override
    public List<Seat> getSeatsByScreen(Long screenId) {
        return seatRepository.findByScreenId(screenId);
    }

    @Override
    public List<Long> findSeatIdsBySeatNumbersForShow(List<String> seatNumbers, Long movieShowId) {
        Screen screen = seatRepository.findScreenByMovieShowId(movieShowId)
                .orElseThrow(() -> new RuntimeException("Screen not found for MovieShow ID: " + movieShowId));

        return seatRepository.findBySeatNumbersAndScreenId(seatNumbers, screen.getId())
                .stream()
                .map(Seat::getId)
                .distinct()
                .collect(Collectors.toList());
    }
}
