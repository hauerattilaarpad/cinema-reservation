package com.hatti.cinema.dto.room;

public record RoomResponse(Long id, String name, int rowCount, int seatsPerRow, int capacity) {
}
