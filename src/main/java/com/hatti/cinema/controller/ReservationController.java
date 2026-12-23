package com.hatti.cinema.controller;

import com.hatti.cinema.dto.reservation.ReservationRequest;
import com.hatti.cinema.dto.reservation.ReservationResponse;
import com.hatti.cinema.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponse create(@AuthenticationPrincipal Jwt jwt,
                                      @Valid @RequestBody ReservationRequest request) {
        return reservationService.create(userId(jwt), request);
    }

    @GetMapping
    public List<ReservationResponse> findByUser(@AuthenticationPrincipal Jwt jwt) {
        return reservationService.findByUser(userId(jwt));
    }

    @PatchMapping("/{id}/cancel")
    public ReservationResponse cancel(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return reservationService.cancel(userId(jwt), id);
    }

    private Long userId(Jwt jwt) {
        return Long.valueOf(jwt.getSubject());
    }
}
