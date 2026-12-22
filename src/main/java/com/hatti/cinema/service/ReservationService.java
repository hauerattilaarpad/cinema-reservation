package com.hatti.cinema.service;

import com.hatti.cinema.dto.reservation.ReservationRequest;
import com.hatti.cinema.dto.reservation.ReservationResponse;

import java.util.List;

public interface ReservationService {
    ReservationResponse create(Long userId, ReservationRequest request);

    List<ReservationResponse> findByUser(Long userId);

    ReservationResponse cancel(Long userId, Long reservationId);
}
