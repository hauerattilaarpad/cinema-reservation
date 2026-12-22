package com.hatti.cinema.dto.seat;

public record SeatAvailabilityResponse(
        Long id,
        int rowNumber,
        int seatNumber,
        boolean available
) {}
