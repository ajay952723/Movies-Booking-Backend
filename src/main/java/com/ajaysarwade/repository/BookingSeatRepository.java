package com.ajaysarwade.repository;

import com.ajaysarwade.model.Booking;
import com.ajaysarwade.model.BookingSeat;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookingSeatRepository extends JpaRepository<BookingSeat,Long> {
    @Query("SELECT CASE WHEN COUNT(bs) > 0 THEN true ELSE false END " +
            "FROM BookingSeat bs " +
            "WHERE bs.seat.id = :seatId AND bs.booking.movieShow.id = :showId AND bs.booking.status = 'BOOKED'")
    boolean isSeatBookedForShow(@Param("seatId") Long seatId, @Param("showId") Long showId);

    @Query("""
    SELECT bs.seat.id 
    FROM BookingSeat bs 
    WHERE bs.booking.movieShow.id = :movieShowId 
      AND bs.booking.status = 'CONFIRMED'
""")
    List<Long> findBookedSeatIdsByMovieShow(@Param("movieShowId") Long movieShowId);

    List<BookingSeat> findByBooking(Booking booking);

    Optional<BookingSeat> findByBookingIdAndSeatId(Long bookingId, Long seatId);

    List<BookingSeat> findByBookingId(Long bookingId);

    @Transactional
    @Modifying
    @Query("DELETE FROM BookingSeat bs WHERE bs.booking.id = :bookingId")
    void deleteByBookingId(@Param("bookingId") Long bookingId);
}
