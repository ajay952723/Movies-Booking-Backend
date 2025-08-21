package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.*;
import com.ajaysarwade.repository.BookingRepository;
import com.ajaysarwade.repository.BookingSeatRepository;
import com.ajaysarwade.repository.MovieShowRepository;
import com.ajaysarwade.repository.SeatRepository;
import com.ajaysarwade.service.OrderSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class OrderSummaryServiceImpl implements OrderSummaryService {


    private final BookingSeatRepository bookingSeatRepository;
    private final BookingRepository bookingRepository;

    @Override
    public List<OrderSummary> getUserOrderSummaries(Long userId) {
        List<Booking> bookings = bookingRepository.findByUserId(userId);
        List<OrderSummary> summaries = new ArrayList<>();

        for (Booking booking : bookings) {
            MovieShow show = booking.getMovieShow();
            List<BookingSeat> bookedSeats = bookingSeatRepository.findByBookingId(booking.getId());
            List<String> seatNumbers = bookedSeats.stream()
                    .map(bs -> bs.getSeat().getSeatNumber())
                    .collect(Collectors.toList());

            BigDecimal ticketPriceTotal = show.getSeatPrice().multiply(BigDecimal.valueOf(seatNumbers.size()));
            BigDecimal baseConvenienceFee = new BigDecimal("54.00");
            BigDecimal cgst = baseConvenienceFee.multiply(BigDecimal.valueOf(0.09));
            BigDecimal sgst = baseConvenienceFee.multiply(BigDecimal.valueOf(0.09));
            BigDecimal convenienceFee = baseConvenienceFee.add(cgst).add(sgst);
            BigDecimal totalPayable = ticketPriceTotal.add(convenienceFee);

            OrderSummary summary = new OrderSummary(
                    show.getMovie().getTitle(),
                    show.getMovie().getLanguage(),
                    show.getScreen().getCinema().getName(),
                    "AUDI " + show.getScreen().getScreenNumber(),
                    "M-Ticket",
                    seatNumbers,
                    show.getShowDate(),
                    show.getShowTime(),
                    ticketPriceTotal,
                    convenienceFee,
                    cgst,
                    sgst,
                    totalPayable
            );
            summaries.add(summary);
        }

        return summaries;
    }

}
