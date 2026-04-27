package com.Booking.Booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByCityAndDateAndMovie(String city, LocalDate date, String movie);
    List<Show> findByTheatreIdAndDate(Long theatreId, LocalDate Date);

}
