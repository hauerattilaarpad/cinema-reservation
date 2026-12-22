package com.hatti.cinema.dto.reservation;

import com.hatti.cinema.entity.enums.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record ReservationResponse(
        Long id,
        Long showtimeId,
        String movieTitle,
        String roomName,
        LocalDateTime startTime,
        ReservationStatus status,
        BigDecimal totalPrice,
        LocalDateTime createdAt,
        List<ReservedSeatResponse> seats
) {}