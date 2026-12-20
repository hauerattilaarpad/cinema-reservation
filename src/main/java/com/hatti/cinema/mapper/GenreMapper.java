package com.hatti.cinema.mapper;

import com.hatti.cinema.dto.genre.GenreRequest;
import com.hatti.cinema.dto.genre.GenreResponse;
import com.hatti.cinema.entity.Genre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface GenreMapper {
    GenreResponse toResponse(Genre genre);

    List<GenreResponse> toResponseList(List<Genre> genres);

    @Mapping(target = "id", ignore = true)
    Genre toEntity(GenreRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(GenreRequest request, @MappingTarget Genre genre);

}
