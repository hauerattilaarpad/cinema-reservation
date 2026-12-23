package com.hatti.cinema.controller;

import com.hatti.cinema.dto.user.UserResponse;
import com.hatti.cinema.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/users")
public class UserController {
    private final UserService userService;

    @PatchMapping("/{id}/promote")
    public UserResponse promoteToAdmin(@PathVariable Long id){
        return userService.promoteToAdmin(id);
    }
}
