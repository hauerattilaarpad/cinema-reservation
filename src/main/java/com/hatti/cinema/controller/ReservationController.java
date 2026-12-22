package com.hatti.cinema.controller;

import com.hatti.cinema.dto.reservation.ReservationRequest;
import com.hatti.cinema.dto.reservation.ReservationResponse;
import com.hatti.cinema.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponse create(@RequestParam Long userId, @Valid @RequestBody ReservationRequest request) {
        return reservationService.create(userId, request);
    }

    @GetMapping
    public List<ReservationResponse> findByUser(@RequestParam Long userId){
        return reservationService.findByUser(userId);
    }

    @PatchMapping("/{id}/cancel")
    public ReservationResponse cancel(@PathVariable Long id, @RequestParam Long userId) {
        return reservationService.cancel(userId, id);
    }
}
