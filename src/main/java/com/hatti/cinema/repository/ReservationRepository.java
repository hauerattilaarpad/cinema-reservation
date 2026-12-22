package com.hatti.cinema.repository;

import com.hatti.cinema.entity.Reservation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @EntityGraph(attributePaths = {"showtime.movie", "showtime.room", "seats.seat"})
    List<Reservation> findByUserIdOrderByCreatedAtDesc(Long userId);

    boolean existsByShowtimeId(Long showtimeId);

    Optional<Reservation> findByIdAndUserId(Long id, Long userId);
}
