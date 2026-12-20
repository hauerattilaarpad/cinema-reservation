package com.hatti.cinema.repository;

import com.hatti.cinema.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByActiveTrue();

    boolean existsByGenresId(Long genreId);
}
