package com.hatti.cinema.controller;

import com.hatti.cinema.dto.seatAvailability.SeatAvailabilityResponse;
import com.hatti.cinema.dto.showtime.ShowtimeRequest;
import com.hatti.cinema.dto.showtime.ShowtimeResponse;
import com.hatti.cinema.service.ShowtimeService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/showtimes")
public class ShowtimeController {
    private final ShowtimeService showtimeService;

    public ShowtimeController(ShowtimeService showtimeService) {
        this.showtimeService = showtimeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShowtimeResponse create(@Valid @RequestBody ShowtimeRequest request) {
        return showtimeService.create(request);
    }

    @GetMapping("/{id}")
    public ShowtimeResponse findById(@PathVariable Long id) {
        return showtimeService.findById(id);
    }

    @GetMapping
    public List<ShowtimeResponse> findByDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return showtimeService.findByDate(date);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        showtimeService.delete(id);
    }

    @GetMapping("/{id}/seats")
    public List<SeatAvailabilityResponse> findSeats(@PathVariable Long id) {
        return showtimeService.findSeats(id);
    }

}
