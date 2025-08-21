package com.ajaysarwade.response;


import com.ajaysarwade.model.MovieShow;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DashboardResponse {
    private long totalBookings;
    private double totalRevenue;
    private long totalUser;
    private List<MovieShow> activeShows;
}
