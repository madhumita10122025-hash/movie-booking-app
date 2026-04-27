package com.Booking.Booking;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "shows")
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long showId;
    private Long theatreId;
    private String city;
    private String movie;
    private LocalDate date;
    private String theatreName;
    private LocalTime showTime;
    private int availableSeats;

    // getters and setters
}
