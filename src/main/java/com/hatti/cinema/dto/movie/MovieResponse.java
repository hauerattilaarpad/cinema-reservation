package com.hatti.cinema.dto.movie;

import com.hatti.cinema.dto.genre.GenreResponse;

import java.util.List;

public record MovieResponse(
        Long id,
        String title,
        String description,
        String posterUrl,
        Integer durationMinutes,
        List<GenreResponse> genres
) {}
