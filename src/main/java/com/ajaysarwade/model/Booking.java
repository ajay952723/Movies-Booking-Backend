    package com.ajaysarwade.model;

    import com.ajaysarwade.domain.BookingStatus;
    import com.fasterxml.jackson.annotation.JsonManagedReference;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.math.BigDecimal;
    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class Booking {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        private User user;

        @ManyToOne
        private MovieShow movieShow;

        @Enumerated(EnumType.STRING)
        private BookingStatus status;

        private BigDecimal totalPrice;

        private LocalDateTime bookedAt;

        @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
        @JsonManagedReference
        private List<BookingSeat> bookingSeats = new ArrayList<>();
    }
