package com.ajaysarwade.request;

import lombok.Data;

@Data
public class CreateMovieRequest {
    private String title;
    private String description;
    private String posterUrl;
    private String backdropUrl;
    private String language;
    private String genre;
    private String format;
    private String tagline;
    private String releaseDate; // format: yyyy-MM-dd
    private double rating;
    private int voteCount;
    private int durationInMinutes;


}
