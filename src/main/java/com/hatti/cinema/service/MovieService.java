package com.hatti.cinema.service;

import com.hatti.cinema.dto.movie.MovieRequest;
import com.hatti.cinema.dto.movie.MovieResponse;

import java.util.List;

public interface MovieService {
    MovieResponse create(MovieRequest request);

    List<MovieResponse> findAll();

    MovieResponse findById(Long id);

    MovieResponse update(Long id, MovieRequest request);

    void delete(Long id);
}
