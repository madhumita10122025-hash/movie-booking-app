package com.Booking.Booking;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {
    private Long showId;
    private Long theatreId;
    private LocalDate Date;
    private LocalTime showTime;
    private int availableSeats;
    private String city;
    private String movie;
    private String theatreName;

    public ShowResponse(Show show) {
        this.showId = show.getShowId();
        this.theatreId = show.getTheatreId();
        this.Date = show.getDate();
        this.showTime = show.getShowTime();
        this.availableSeats = show.getAvailableSeats();
        this.city=show.getCity();
        this.movie=show.getMovie();
        this.theatreName=show.getTheatreName();
    }

}
