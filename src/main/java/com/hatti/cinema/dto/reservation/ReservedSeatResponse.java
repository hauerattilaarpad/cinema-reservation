package com.hatti.cinema.dto.reservation;

import java.math.BigDecimal;

public record ReservedSeatResponse(
        Long seatId, int rowNumber, int seatNumber, BigDecimal price
) {}