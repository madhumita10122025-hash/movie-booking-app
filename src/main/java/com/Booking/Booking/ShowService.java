package com.Booking.Booking;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowService {
    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public List<ShowDTO> getShows(String city, LocalDate date, String movie) {
        List<Show> shows = showRepository.findByCityAndDateAndMovie(city, date, movie);
        return shows.stream()
                .map(s -> new ShowDTO(s.getTheatreName(), s.getShowTime(), s.getAvailableSeats()))
                .collect(Collectors.toList());
    }
    public ShowResponse createShow(ShowRequest request) {
        Show show = new Show();
        show.setTheatreId(request.getTheatreId());
        show.setDate(request.getDate());
        show.setShowTime(request.getShowTime());
        show.setAvailableSeats(request.getAvailableSeats());
        show.setCity(request.getCity());
        show.setMovie(request.getMovie());
        show.setTheatreName(request.getTheatreName());
        showRepository.save(show);
        return new ShowResponse(show);
    }
    public ShowResponse updateShow(Long showId, ShowRequest request) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));
        show.setDate(request.getDate());
        show.setShowTime(request.getShowTime());
        show.setAvailableSeats(request.getAvailableSeats());
        show.setCity(request.getCity());
        show.setMovie(request.getMovie());
        show.setTheatreName(request.getTheatreName());
        showRepository.save(show);
        return new ShowResponse(show);
    }
    public String deleteShow(Long showId) {
        if (showRepository.existsById(showId)) {
            showRepository.deleteById(showId);
            return "success";
        } else {
            return "fail";
        }
    }

    public List<ShowResponse> getShowsForTheatre(Long theatreId, LocalDate date) {
        return showRepository.findByTheatreIdAndDate(theatreId, date)
                .stream()
                .map(ShowResponse::new)
                .collect(Collectors.toList());
    }


}
