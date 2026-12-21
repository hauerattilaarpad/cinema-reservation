package com.hatti.cinema.dto.room;

import jakarta.validation.constraints.*;

public record RoomRequest(
        @NotBlank @Size(max = 255) String name,
        @NotNull @Min(1) @Max(30) Integer rowCount,
        @NotNull @Min(1) @Max(50) Integer seatsPerRow
) {}

