package com.hatti.cinema.repository;

import com.hatti.cinema.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUserIdOrderByCreatedAtDesc(Long userId);

    boolean existsByShowtimeId(Long showtimeId);
}
