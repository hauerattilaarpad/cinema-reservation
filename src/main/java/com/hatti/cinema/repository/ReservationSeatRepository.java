package com.hatti.cinema.repository;

import com.hatti.cinema.entity.ReservationSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface ReservationSeatRepository extends JpaRepository<ReservationSeat, Long> {
    @Query("SELECT rs.seat.id FROM ReservationSeat rs WHERE rs.showtime.id = :showtimeId AND rs.active = true")
    Set<Long> findOccupiedSeatIds(Long showtimeId);
}
