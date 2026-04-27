package com.Booking.Booking;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowRequest {
    private String city;
    private String movie;
    private String theatreName;
    private Long theatreId;
    private LocalDate Date;
    private LocalTime showTime;
    private int availableSeats;

}
