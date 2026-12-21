package com.hatti.cinema.dto.movie;

import jakarta.validation.constraints.*;

import java.util.Set;

public record MovieRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank String description,
        @Size(max = 255) String posterUrl,
        @NotNull @Positive Integer durationMinutes,
        @NotEmpty Set<Long> genreIds
) {}
