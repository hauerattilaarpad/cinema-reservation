CREATE UNIQUE INDEX uk_reservation_seats_showtime_seat_active
    ON reservation_seats (showtime_id, seat_id)
    WHERE active = TRUE;
