package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.MovieShow;
import com.ajaysarwade.repository.BookingRepository;
import com.ajaysarwade.repository.MovieShowRepository;
import com.ajaysarwade.repository.UserRepository;
import com.ajaysarwade.response.DashboardResponse;
import com.ajaysarwade.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor

public class DashboardServiceImpl implements DashboardService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final MovieShowRepository showRepository;

    @Override
    public DashboardResponse getDashboardData() {
        long totalBookings = bookingRepository.count();
        double totalRevenue = bookingRepository.getTotalRevenue() != null
                ? bookingRepository.getTotalRevenue()
                : 0.0;
        long totalUsers = userRepository.count();

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        List<MovieShow> activeShows = showRepository.findActiveShows(today, now);

        return new DashboardResponse(totalBookings, totalRevenue, totalUsers, activeShows);
    }


}
