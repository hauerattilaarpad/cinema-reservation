package com.hatti.cinema.service.impl;

import com.hatti.cinema.dto.user.UserResponse;
import com.hatti.cinema.entity.User;
import com.hatti.cinema.entity.enums.Role;
import com.hatti.cinema.exception.ResourceNotFoundException;
import com.hatti.cinema.mapper.UserMapper;
import com.hatti.cinema.repository.UserRepository;
import com.hatti.cinema.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @Override
    @Transactional
    public UserResponse promoteToAdmin(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User",id));
        user.setRole(Role.ADMIN);
        return userMapper.toResponse(user);

    }
}
