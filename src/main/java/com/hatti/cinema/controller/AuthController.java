package com.hatti.cinema.controller;

import com.hatti.cinema.dto.auth.LoginRequest;
import com.hatti.cinema.dto.auth.LoginResponse;
import com.hatti.cinema.dto.auth.RegisterRequest;
import com.hatti.cinema.dto.user.UserResponse;
import com.hatti.cinema.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
