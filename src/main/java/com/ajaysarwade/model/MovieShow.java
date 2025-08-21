package com.ajaysarwade.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieShow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Movie movie;

    @ManyToOne
    private Screen screen;

    @ManyToOne
    @JoinColumn(name = "cinema_id")
    @JsonBackReference(value = "cinema-movieshow")
    private Cinema cinema;

    @ManyToOne
    @JoinColumn(name = "city_id")
    @JsonBackReference(value = "city-movieshow")
    private City city;


    private LocalDate showDate;
    private LocalTime showTime;

    private BigDecimal seatPrice;
}
