package com.hatti.cinema.dto.seatAvailability;

public record SeatAvailabilityResponse(
        Long id,
        int rowNumber,
        int seatNumber,
        boolean available
) {}
