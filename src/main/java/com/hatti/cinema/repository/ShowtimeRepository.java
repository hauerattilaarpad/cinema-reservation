package com.hatti.cinema.repository;

import com.hatti.cinema.entity.Showtime;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    boolean existsByMovieIdAndStartTimeAfter(Long movieId, LocalDateTime time);

    boolean existsByRoomIdAndStartTimeAfter(Long roomId, LocalDateTime time);

    boolean existsByRoomId(Long roomId);

    @Query("SELECT COUNT(s) > 0 FROM Showtime s WHERE s.room.id = :roomId AND s.startTime < :end AND s.endTime > :start")
    boolean existsOverlapping(Long roomId, LocalDateTime start, LocalDateTime end);

    @Query("""
        SELECT s FROM Showtime s
        JOIN FETCH s.movie
        JOIN FETCH s.room
        WHERE s.startTime >= :from AND s.startTime < :to
        ORDER BY s.startTime
        """)
    List<Showtime> findAllBetween(LocalDateTime from, LocalDateTime to);

    @EntityGraph(attributePaths = {"movie", "room"})
    Optional<Showtime> findWithDetailsById(Long id);
}
