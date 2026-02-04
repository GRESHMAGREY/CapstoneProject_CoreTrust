package com.learn.user_service.service;

import java.util.List;

import com.learn.user_service.dto.UpdateUserRequestDTO;
import com.learn.user_service.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO getUserById(Long userId);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUserByAdmin(Long userId, UpdateUserRequestDTO dto);

    void deactivateUser(Long userId);
}
