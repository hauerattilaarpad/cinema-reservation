package com.hatti.cinema.dto.user;

import com.hatti.cinema.entity.enums.Role;

public record UserResponse(
        Long id,
        String email,
        String firstName,
        String lastName,
        Role role
) {}
