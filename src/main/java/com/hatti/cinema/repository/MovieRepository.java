package com.hatti.cinema.repository;

import com.hatti.cinema.entity.Movie;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    @EntityGraph(attributePaths = "genres")
    List<Movie> findByActiveTrueOrderByTitleAsc();

    @EntityGraph(attributePaths = "genres")
    Optional<Movie> findByIdAndActiveTrue(Long id);

    boolean existsByGenresId(Long genreId);
}
