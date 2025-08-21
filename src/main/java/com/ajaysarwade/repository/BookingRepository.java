package com.ajaysarwade.repository;

import com.ajaysarwade.model.Booking;
import com.ajaysarwade.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findAllByUserOrderByBookedAtDesc(User user);

    List<Booking> findByUserId(Long userId);

    @Query("SELECT SUM(b.totalPrice) FROM Booking b")
    Double getTotalRevenue();
}
