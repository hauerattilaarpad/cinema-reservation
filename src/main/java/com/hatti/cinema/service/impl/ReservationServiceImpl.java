package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.reservation.ReservationRequest;
import com.hatti.cinema.dto.reservation.ReservationResponse;
import com.hatti.cinema.entity.*;
import com.hatti.cinema.exception.BusinessRuleException;
import com.hatti.cinema.exception.ConflictException;
import com.hatti.cinema.exception.ResourceNotFoundException;
import com.hatti.cinema.mapper.ReservationMapper;
import com.hatti.cinema.repository.*;
import com.hatti.cinema.service.ReservationService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Service
public class ReservationServiceImpl implements ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationSeatRepository reservationSeatRepository;
    private final ShowtimeRepository showtimeRepository;
    private final SeatRepository seatRepository;
    private final UserRepository userRepository;
    private final ReservationMapper reservationMapper;

    public ReservationServiceImpl(ReservationRepository reservationRepository, ReservationSeatRepository reservationSeatRepository, ShowtimeRepository showtimeRepository, SeatRepository seatRepository, UserRepository userRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationSeatRepository = reservationSeatRepository;
        this.showtimeRepository = showtimeRepository;
        this.seatRepository = seatRepository;
        this.userRepository = userRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    @Transactional
    public ReservationResponse create(Long userId, ReservationRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));
        Showtime showtime = showtimeRepository.findWithDetailsById(request.showtimeId())
                .orElseThrow(() -> new ResourceNotFoundException("Showtime", request.showtimeId()));

        if (showtime.hasStarted()) {
            throw new BusinessRuleException("Cannot book seats for a showtime that has already started.");
        }

        List<Seat> seats = loadSeats(request.seatIds(), showtime);
        ensureSeatsAreFree(request.seatIds(), showtime.getId());

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setShowtime(showtime);
        reservation.setTotalPrice(showtime.getPrice().multiply(BigDecimal.valueOf(seats.size())));

        for (Seat seat : seats) {
            ReservationSeat reservationSeat = new ReservationSeat();
            reservationSeat.setSeat(seat);
            reservationSeat.setShowtime(showtime);
            reservationSeat.setPrice(showtime.getPrice());
            reservation.addSeat(reservationSeat);
        }

        try {
            return reservationMapper.toResponse(reservationRepository.saveAndFlush(reservation));
        } catch (DataIntegrityViolationException ex) {
            throw new ConflictException("One or more seats have just been booked by someone else.");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> findByUser(Long userId) {
        return reservationMapper.toResponseList(reservationRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    @Override
    @Transactional
    public ReservationResponse cancel(Long userId, Long reservationId) {
        Reservation reservation = reservationRepository.findByIdAndUserId(reservationId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        reservation.cancel();
        return reservationMapper.toResponse(reservation);
    }

    private List<Seat> loadSeats(Set<Long> seatIds, Showtime showtime) {
        List<Seat> seats = seatRepository.findAllById(seatIds).stream()
                .sorted(Comparator.comparing(Seat::getId))
                .toList();
        if (seats.size() != seatIds.size()) {
            throw new ResourceNotFoundException("One or more seats not found.");
        }
        Long roomId = showtime.getRoom().getId();
        if (seats.stream().anyMatch(seat -> !seat.getRoom().getId().equals(roomId))) {
            throw new BusinessRuleException("All seats must belong to the showtime's room.");
        }
        return seats;
    }

    private void ensureSeatsAreFree(Set<Long> seatIds, Long showtimeId) {
        Set<Long> occupied = reservationSeatRepository.findOccupiedSeatIds(showtimeId);
        if (seatIds.stream().anyMatch(occupied::contains)) {
            throw new ConflictException("One or more seats are already booked.");
        }
    }
}
