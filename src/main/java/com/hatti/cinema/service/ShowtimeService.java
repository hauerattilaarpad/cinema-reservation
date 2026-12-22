package com.hatti.cinema.service;

import com.hatti.cinema.dto.seatAvailability.SeatAvailabilityResponse;
import com.hatti.cinema.dto.showtime.ShowtimeRequest;
import com.hatti.cinema.dto.showtime.ShowtimeResponse;

import java.time.LocalDate;
import java.util.List;

public interface ShowtimeService {
    ShowtimeResponse create(ShowtimeRequest request);

    ShowtimeResponse findById(Long id);

    List<ShowtimeResponse> findByDate(LocalDate date);

    void delete(Long id);

    List<SeatAvailabilityResponse> findSeats(Long showtimeId);
}
