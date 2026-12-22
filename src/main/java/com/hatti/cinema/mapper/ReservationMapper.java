package com.hatti.cinema.mapper;

import com.hatti.cinema.dto.reservation.ReservationResponse;
import com.hatti.cinema.dto.reservation.ReservedSeatResponse;
import com.hatti.cinema.entity.Reservation;
import com.hatti.cinema.entity.ReservationSeat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ReservationMapper {

    @Mapping(source = "showtime.id", target = "showtimeId")
    @Mapping(source = "showtime.movie.title", target = "movieTitle")
    @Mapping(source = "showtime.room.name", target = "roomName")
    @Mapping(source = "showtime.startTime", target = "startTime")
    ReservationResponse toResponse(Reservation reservation);

    List<ReservationResponse> toResponseList(List<Reservation> reservations);

    @Mapping(source = "seat.id", target = "seatId")
    @Mapping(source = "seat.rowNumber", target = "rowNumber")
    @Mapping(source = "seat.seatNumber", target = "seatNumber")
    ReservedSeatResponse toSeatResponse(ReservationSeat reservationSeat);
}