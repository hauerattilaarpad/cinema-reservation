package com.hatti.cinema.service;

import com.hatti.cinema.dto.reservation.ReservationRequest;
import com.hatti.cinema.dto.reservation.ReservationResponse;

public interface ReservationService {
    ReservationResponse create(Long userId, ReservationRequest request);
}
