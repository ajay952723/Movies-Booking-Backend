package com.ajaysarwade.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cinema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String address;

    @ManyToOne
    @JoinColumn(name = "city_id")
    @JsonBackReference // Cinema → City
    private City city;

    @OneToMany(mappedBy = "cinema", cascade = CascadeType.ALL)
    @JsonManagedReference // Cinema → Screens
    private List<Screen> screens;

    @OneToMany(mappedBy = "cinema", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "cinema-movieshow")
    private List<MovieShow> movieShows;
}
