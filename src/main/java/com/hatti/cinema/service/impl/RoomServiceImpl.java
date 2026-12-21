package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.room.RoomRequest;
import com.hatti.cinema.dto.room.RoomResponse;
import com.hatti.cinema.dto.seat.SeatResponse;
import com.hatti.cinema.entity.Room;
import com.hatti.cinema.entity.Seat;
import com.hatti.cinema.exception.ConflictException;
import com.hatti.cinema.exception.ResourceNotFoundException;
import com.hatti.cinema.mapper.RoomMapper;
import com.hatti.cinema.repository.RoomRepository;
import com.hatti.cinema.repository.SeatRepository;
import com.hatti.cinema.repository.ShowtimeRepository;
import com.hatti.cinema.service.RoomService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private final SeatRepository seatRepository;
    private final ShowtimeRepository showtimeRepository;
    private final RoomMapper roomMapper;

    public RoomServiceImpl(RoomRepository roomRepository, SeatRepository seatRepository, ShowtimeRepository showtimeRepository, RoomMapper roomMapper) {
        this.roomRepository = roomRepository;
        this.seatRepository = seatRepository;
        this.showtimeRepository = showtimeRepository;
        this.roomMapper = roomMapper;
    }

    @Override
    @Transactional
    public RoomResponse create(RoomRequest request) {
        if (roomRepository.existsByName(request.name())) {
            throw new ConflictException("Room already exists: " + request.name());
        }
        Room room = roomMapper.toEntity(request);
        for (int row = 1; row <= room.getRowCount(); row++) {
            for (int number = 1; number <= room.getSeatsPerRow(); number++) {
                Seat seat = new Seat();
                seat.setRowNumber(row);
                seat.setSeatNumber(number);
                room.addSeat(seat);
            }
        }
        return roomMapper.toResponse(roomRepository.save(room));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> findAll() {
        return roomMapper.toResponseList(roomRepository.findAll(Sort.by("name")));
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse findById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room", id));
        return roomMapper.toResponse(room);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SeatResponse> findSeats(Long roomId) {
        if (!roomRepository.existsById(roomId)) {
            throw new ResourceNotFoundException("Room", roomId);
        }
        return roomMapper.toSeatResponseList(
                seatRepository.findByRoomIdOrderByRowNumberAscSeatNumberAsc(roomId)
        );
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new ResourceNotFoundException("Room", id);
        }
        if (showtimeRepository.existsByRoomId(id)) {
            throw new ConflictException("Room has showtimes and cannot be deleted.");
        }
        roomRepository.deleteById(id);
    }
}
