package com.hatti.cinema.dto.showtime;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ShowtimeRequest(
        @NotNull Long movieId,
        @NotNull Long roomId,
        @NotNull @Future LocalDateTime startTime,
        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal price
) {}