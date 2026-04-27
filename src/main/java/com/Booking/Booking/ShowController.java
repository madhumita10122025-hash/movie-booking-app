package com.Booking.Booking;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/shows")
public class ShowController {
    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @GetMapping
    public ResponseEntity<List<ShowDTO>> getShows(
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam String movie) {
        List<ShowDTO> shows = showService.getShows(city, date, movie);
        return ResponseEntity.ok(shows);
    }
    @PostMapping
    public ResponseEntity<ShowResponse> createShow(@RequestBody ShowRequest request) {
        return ResponseEntity.ok(showService.createShow(request));
    }

    @PutMapping("/{showId}")
    public ResponseEntity<ShowResponse> updateShow(@PathVariable Long showId,
                                                   @RequestBody ShowRequest request) {
        return ResponseEntity.ok(showService.updateShow(showId, request));
    }

    @DeleteMapping("/{showId}")
    public ResponseEntity<String> deleteShow(@PathVariable Long showId) {
        String result = showService.deleteShow(showId);
        if(result.equals("success"))
            return ResponseEntity.ok("Show deleted successfully.");
        else
          return ResponseEntity.status(HttpStatus.NOT_FOUND)
                  .body("Show not found.");
    }

    @GetMapping("/{theatreId}/{date}")
    public ResponseEntity<List<ShowResponse>> getShowsForTheatre(
            @PathVariable Long theatreId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(showService.getShowsForTheatre(theatreId, date));
    }

}