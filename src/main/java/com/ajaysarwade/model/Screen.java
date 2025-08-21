package com.ajaysarwade.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String screenNumber;

    @ManyToOne
    @JoinColumn(name = "cinema_id")
    @JsonBackReference // Screen → Cinema
    private Cinema cinema;

}
