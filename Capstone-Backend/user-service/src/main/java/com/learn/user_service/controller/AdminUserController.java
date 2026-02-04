package com.learn.user_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.user_service.dto.UpdateUserRequestDTO;
import com.learn.user_service.dto.UserResponseDTO;
import com.learn.user_service.service.UserService;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{userId}")
    public UserResponseDTO updateUser(
            @PathVariable Long userId,
            @RequestBody UpdateUserRequestDTO dto
    ) {
        return userService.updateUserByAdmin(userId, dto);
    }

    @DeleteMapping("/{userId}")
    public String deactivateUser(@PathVariable Long userId) {
        userService.deactivateUser(userId);
        return "User deactivated successfully";
    }
}

