package com.Booking.Booking;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowDTO {
        private String theatreName;
        private LocalTime showTime;
        private int availableSeats;

    }


