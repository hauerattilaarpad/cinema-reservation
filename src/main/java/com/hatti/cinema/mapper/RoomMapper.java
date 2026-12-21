package com.hatti.cinema.mapper;

import com.hatti.cinema.dto.room.RoomRequest;
import com.hatti.cinema.dto.room.RoomResponse;
import com.hatti.cinema.dto.seat.SeatResponse;
import com.hatti.cinema.entity.Room;
import com.hatti.cinema.entity.Seat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RoomMapper {

    @Mapping(target = "capacity", expression = "java(room.getRowCount() * room.getSeatsPerRow())")
    RoomResponse toResponse(Room room);

    List<RoomResponse> toResponseList(List<Room> rooms);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seats", ignore = true)
    Room toEntity(RoomRequest request);

    SeatResponse toSeatResponse(Seat seat);

    List<SeatResponse> toSeatResponseList(List<Seat> seats);
}