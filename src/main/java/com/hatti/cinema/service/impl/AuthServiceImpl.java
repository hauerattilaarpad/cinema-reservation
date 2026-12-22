package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.auth.RegisterRequest;
import com.hatti.cinema.dto.user.UserResponse;
import com.hatti.cinema.entity.User;
import com.hatti.cinema.exception.ConflictException;
import com.hatti.cinema.mapper.UserMapper;
import com.hatti.cinema.repository.UserRepository;
import com.hatti.cinema.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = request.email().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email is already registered.");
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());

        return userMapper.toResponse(userRepository.save(user));
    }
}
