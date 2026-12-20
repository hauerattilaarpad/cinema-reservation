package com.hatti.cinema.service;

import com.hatti.cinema.dto.genre.GenreRequest;
import com.hatti.cinema.dto.genre.GenreResponse;

import java.util.List;

public interface GenreService {
    GenreResponse create(GenreRequest request);

    List<GenreResponse> findAll();

    GenreResponse findById(Long id);

    GenreResponse update(Long id, GenreRequest request);

    void delete(Long id);
}
