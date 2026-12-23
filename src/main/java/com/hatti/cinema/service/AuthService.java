package com.hatti.cinema.service;

import com.hatti.cinema.dto.auth.LoginRequest;
import com.hatti.cinema.dto.auth.LoginResponse;
import com.hatti.cinema.dto.auth.RegisterRequest;
import com.hatti.cinema.dto.user.UserResponse;

public interface AuthService {
    UserResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
