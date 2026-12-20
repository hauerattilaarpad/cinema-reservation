package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.genre.GenreRequest;
import com.hatti.cinema.dto.genre.GenreResponse;
import com.hatti.cinema.entity.Genre;
import com.hatti.cinema.exception.ConflictException;
import com.hatti.cinema.exception.ResourceNotFoundException;
import com.hatti.cinema.mapper.GenreMapper;
import com.hatti.cinema.repository.GenreRepository;
import com.hatti.cinema.repository.MovieRepository;
import com.hatti.cinema.service.GenreService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GenreServiceImpl implements GenreService {
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final GenreMapper genreMapper;

    public GenreServiceImpl(GenreRepository genreRepository, MovieRepository movieRepository, GenreMapper genreMapper) {
        this.genreRepository = genreRepository;
        this.movieRepository = movieRepository;
        this.genreMapper = genreMapper;
    }

    @Override
    @Transactional
    public GenreResponse create(GenreRequest request) {
        if (genreRepository.existsByNameIgnoreCase(request.name())) {
            throw new ConflictException("Genre already exists: " + request.name());
        }
        Genre genre = genreMapper.toEntity(request);
        Genre saved = genreRepository.save(genre);
        return genreMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GenreResponse> findAll() {
        return genreMapper.toResponseList(genreRepository.findAll(Sort.by("name")));
    }

    @Override
    @Transactional(readOnly = true)
    public GenreResponse findById(Long id) {
        Genre genre = genreRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Genre", id));
        return genreMapper.toResponse(genre);
    }

    @Override
    @Transactional
    public GenreResponse update(Long id, GenreRequest request) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre", id));

        if (genreRepository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
            throw new ConflictException("Genre already exists: " + request.name());
        }

        genreMapper.updateEntity(request, genre);
        return genreMapper.toResponse(genre);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!genreRepository.existsById(id)) {
            throw new ResourceNotFoundException("Genre", id);
        }
        if (movieRepository.existsByGenresId(id)) {
            throw new ConflictException("Genre is used by movies and cannot be deleted.");
        }
        genreRepository.deleteById(id);
    }
}
