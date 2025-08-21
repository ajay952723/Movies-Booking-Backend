package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.domain.BookingStatus;
import com.ajaysarwade.exception.SeatAlreadyBookedException;
import com.ajaysarwade.model.*;
import com.ajaysarwade.repository.*;
import com.ajaysarwade.service.BookingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final UserRepository userRepository;
    private final MovieShowRepository movieShowRepository;
    private final SeatRepository seatRepository;

    @Override
    @Transactional
    public Booking bookSeats(Long userId, Long movieShowId, List<Long> seatIds) {

        List<Long> bookedSeatIds = bookingSeatRepository.findBookedSeatIdsByMovieShow(movieShowId);

        // Step 2: Check if any requested seat is already booked
        for (Long seatId : seatIds) {
            if (bookedSeatIds.contains(seatId)) {
                throw new SeatAlreadyBookedException("Seat ID " + seatId + " is already booked for this show.");
            }
        }

        if (seatIds.size()> 5 ){
            throw  new IllegalArgumentException("cannot book more than 5 seats");
        }
        System.out.println("Seat IDs received for booking: " + seatIds);

        User user = userRepository.findById(userId).
                orElseThrow(()-> new RuntimeException("User not found"));

        MovieShow movieShow = movieShowRepository.findById(movieShowId)
                .orElseThrow(() -> new RuntimeException("Movie show not found"));

        for(Long seatId : seatIds){
            boolean isAlreadyBooked = bookingSeatRepository.isSeatBookedForShow(seatId,movieShowId);
            if (isAlreadyBooked){
                throw new IllegalStateException("Seat ID " + seatId + " is already booked.");
            }
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setMovieShow(movieShow);
        booking.setStatus(BookingStatus.PENDING);
        booking.setBookedAt(LocalDateTime.now());
        booking.setTotalPrice(movieShow.getSeatPrice().multiply(BigDecimal.valueOf(seatIds.size())));

        bookingRepository.save(booking);

        for (Long seatId : seatIds) {
            Seat seat = seatRepository.findById(seatId)
                    .orElseThrow(() -> new RuntimeException("Seat not found"));

            BookingSeat bookingSeat = new BookingSeat();
            bookingSeat.setBooking(booking);
            bookingSeat.setSeat(seat);
            bookingSeatRepository.save(bookingSeat);
        }

        return booking;

    }

    @Override
    public Booking confirmBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }


    @Override
    @Transactional
    public Booking cancelBookings(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled.");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }


    @Override
    public Booking updateSeat(Long bookingId, Long oldSeatId, Long newSeatId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        boolean newSeatBooked = bookingSeatRepository.
                isSeatBookedForShow(newSeatId, booking.getMovieShow().getId());

        if(newSeatBooked){
            throw new IllegalArgumentException("New Seat is already booked");
        }

        BookingSeat bookingSeat = bookingSeatRepository.findByBookingIdAndSeatId(bookingId,oldSeatId)
                .orElseThrow(() -> new RuntimeException("Old seat not found in booking"));

        Seat newSeat = seatRepository.findById(newSeatId)
                .orElseThrow(() -> new RuntimeException("New seat not found"));

        bookingSeat.setSeat(newSeat);
        bookingSeatRepository.save(bookingSeat);

        return booking;

    }

    @Override
    public List<Booking> getUserBookings(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findAllByUserOrderByBookedAtDesc(user);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
