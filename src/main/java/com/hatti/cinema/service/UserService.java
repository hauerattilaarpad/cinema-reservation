package com.hatti.cinema.service;

import com.hatti.cinema.dto.user.UserResponse;

public interface UserService {
    UserResponse promoteToAdmin(Long id);
}
