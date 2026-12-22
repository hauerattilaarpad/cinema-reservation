package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.seatAvailability.SeatAvailabilityResponse;
import com.hatti.cinema.dto.showtime.ShowtimeRequest;
import com.hatti.cinema.dto.showtime.ShowtimeResponse;
import com.hatti.cinema.entity.Movie;
import com.hatti.cinema.entity.Room;
import com.hatti.cinema.entity.Showtime;
import com.hatti.cinema.exception.ConflictException;
import com.hatti.cinema.exception.ResourceNotFoundException;
import com.hatti.cinema.mapper.ShowtimeMapper;
import com.hatti.cinema.repository.*;
import com.hatti.cinema.service.ShowtimeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class ShowtimeServiceImpl implements ShowtimeService {
    private static final Duration CLEANING_TIME = Duration.ofMinutes(15);
    private final ShowtimeRepository showtimeRepository;
    private final MovieRepository movieRepository;
    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;
    private final ShowtimeMapper showtimeMapper;
    private final SeatRepository seatRepository;
    private final ReservationSeatRepository reservationSeatRepository;


    public ShowtimeServiceImpl(ShowtimeRepository showtimeRepository, MovieRepository movieRepository, RoomRepository roomRepository, ReservationRepository reservationRepository, ShowtimeMapper mapper, SeatRepository seatRepository, ReservationSeatRepository reservationSeatRepository) {
        this.showtimeRepository = showtimeRepository;
        this.movieRepository = movieRepository;
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
        this.showtimeMapper = mapper;
        this.seatRepository = seatRepository;
        this.reservationSeatRepository = reservationSeatRepository;
    }

    @Override
    @Transactional
    public ShowtimeResponse create(ShowtimeRequest request) {
        Movie movie = movieRepository.findByIdAndActiveTrue(request.movieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie", request.movieId()));
        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room", request.roomId()));

        LocalDateTime start = request.startTime();
        LocalDateTime end = start
                .plusMinutes(movie.getDurationMinutes())
                .plus(CLEANING_TIME);

        if (showtimeRepository.existsOverlapping(room.getId(), start, end)) {
            throw new ConflictException("Room " + room.getName() + " is already booked in this time slot.");
        }

        Showtime showtime = new Showtime();
        showtime.setMovie(movie);
        showtime.setRoom(room);
        showtime.setStartTime(start);
        showtime.setEndTime(end);
        showtime.setPrice(request.price());

        return showtimeMapper.toResponse(showtimeRepository.save(showtime));
    }

    @Override
    @Transactional(readOnly = true)
    public ShowtimeResponse findById(Long id) {
        Showtime showtime = showtimeRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Showtime", id));
        return showtimeMapper.toResponse(showtime);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShowtimeResponse> findByDate(LocalDate date) {
        LocalDateTime from = date.atStartOfDay();
        LocalDateTime to = date.plusDays(1).atStartOfDay();
        List<Showtime> showtimes = showtimeRepository.findAllBetween(from, to);
        return showtimeMapper.toResponseList(showtimes);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!showtimeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Showtime", id);
        }
        if (reservationRepository.existsByShowtimeId(id)) {
            throw new ConflictException("Showtime has reservations and cannot be deleted.");
        }
        showtimeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SeatAvailabilityResponse> findSeats(Long showtimeId) {
        Showtime showtime = showtimeRepository.findById(showtimeId)
                .orElseThrow(() -> new ResourceNotFoundException("Showtime", showtimeId));

        Set<Long> occupiedSeatIds = reservationSeatRepository.findOccupiedSeatIds(showtimeId);
        return seatRepository.findByRoomIdOrderByRowNumberAscSeatNumberAsc(showtime.getRoom().getId())
                .stream()
                .map(seat -> new SeatAvailabilityResponse(
                        seat.getId(),
                        seat.getRowNumber(),
                        seat.getSeatNumber(),
                        !occupiedSeatIds.contains(seat.getId())
                )).toList();
    }
}
