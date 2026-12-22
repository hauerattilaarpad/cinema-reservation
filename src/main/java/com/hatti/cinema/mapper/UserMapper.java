package com.hatti.cinema.mapper;

import com.hatti.cinema.dto.user.UserResponse;
import com.hatti.cinema.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface UserMapper {


    UserResponse toResponse(User user);
}
