package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.movie.MovieRequest;
import com.hatti.cinema.dto.movie.MovieResponse;
import com.hatti.cinema.entity.Genre;
import com.hatti.cinema.entity.Movie;
import com.hatti.cinema.exception.ConflictException;
import com.hatti.cinema.exception.ResourceNotFoundException;
import com.hatti.cinema.mapper.MovieMapper;
import com.hatti.cinema.repository.GenreRepository;
import com.hatti.cinema.repository.MovieRepository;
import com.hatti.cinema.repository.ShowtimeRepository;
import com.hatti.cinema.service.MovieService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {
    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final ShowtimeRepository showtimeRepository;
    private final MovieMapper movieMapper;

    public MovieServiceImpl(MovieRepository movieRepository, GenreRepository genreRepository,
                            ShowtimeRepository showtimeRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.showtimeRepository = showtimeRepository;
        this.movieMapper = movieMapper;
    }

    @Override
    @Transactional
    public MovieResponse create(MovieRequest request) {
        Movie movie = movieMapper.toEntity(request);
        movie.setGenres(resolveGenres(request.genreIds()));
        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponse> findAll() {
        return movieMapper.toResponseList(movieRepository.findByActiveTrueOrderByTitleAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public MovieResponse findById(Long id) {
        Movie movie = movieRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
        return movieMapper.toResponse(movie);
    }

    @Override
    @Transactional
    public MovieResponse update(Long id, MovieRequest request) {
        Movie movie = movieRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
        movieMapper.updateEntity(request, movie);
        movie.setGenres(resolveGenres(request.genreIds()));
        return movieMapper.toResponse(movie);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Movie movie = movieRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
        if (showtimeRepository.existsByMovieIdAndStartTimeAfter(id, LocalDateTime.now())) {
            throw new ConflictException("Movie has upcoming showtimes and cannot be deleted.");
        }
        movie.setActive(false);
    }

    private Set<Genre> resolveGenres(Set<Long> genreIds) {
        List<Genre> genres = genreRepository.findAllById(genreIds);
        if (genres.size() != genreIds.size()) {
            Set<Long> foundIds = genres.stream().map(Genre::getId).collect(Collectors.toSet());
            Set<Long> missingIds = new HashSet<>(genreIds);
            missingIds.removeAll(foundIds);
            throw new ResourceNotFoundException("Genres not found: " + missingIds);
        }
        return new HashSet<>(genres);
    }
}
