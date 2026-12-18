package com.hatti.cinema.repository;

import com.hatti.cinema.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByRoomIdOrderByRowNumberAscSeatNumberAsc(Long roomId);
}
