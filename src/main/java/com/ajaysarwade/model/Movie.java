package com.ajaysarwade.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String posterUrl;
    private String backdropUrl;

    private String language;
    private String genre;
    private String format;
    private String tagline;

    private LocalDate releaseDate;

    private double rating;
    private int voteCount;
    private int durationInMinutes;
}
