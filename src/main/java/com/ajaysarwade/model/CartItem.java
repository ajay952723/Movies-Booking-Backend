package com.ajaysarwade.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cart cart;

    @ManyToOne
    private MovieShow movieShow;

    @ManyToMany
    @JoinTable(
            name = "cart_item_seats",
            joinColumns = @JoinColumn(name = "cart_item_id"),
            inverseJoinColumns = @JoinColumn(name = "seat_id")
    )
    private List<Seat> selectedSeats = new ArrayList<>();

    private BigDecimal seatPrice; // per seat

    private BigDecimal subTotal; // seatPrice * number of seats
}


