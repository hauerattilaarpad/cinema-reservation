package com.hatti.cinema.service;

import com.hatti.cinema.dto.room.RoomRequest;
import com.hatti.cinema.dto.room.RoomResponse;
import com.hatti.cinema.dto.seat.SeatResponse;

import java.util.List;

public interface RoomService {
    RoomResponse create(RoomRequest request);

    List<RoomResponse> findAll();

    RoomResponse findById(Long id);

    List<SeatResponse> findSeats(Long roomId);

    void delete(Long id);
}
