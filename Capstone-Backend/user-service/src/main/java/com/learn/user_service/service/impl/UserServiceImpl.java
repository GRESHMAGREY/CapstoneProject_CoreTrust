package com.learn.user_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.learn.user_service.dto.UpdateUserRequestDTO;
import com.learn.user_service.dto.UserResponseDTO;
import com.learn.user_service.exception.ResourceNotFoundException;
import com.learn.user_service.model.User;
import com.learn.user_service.repository.UserRepository;
import com.learn.user_service.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // USER
    @Override
    public UserResponseDTO getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        return new UserResponseDTO(
                user.getUserId(),
                user.getUsername(),
                user.getRole()
        );
    }

    // ADMIN
    @Override
    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getUserId(),
                        user.getUsername(),
                        user.getRole()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO updateUserByAdmin(Long userId, UpdateUserRequestDTO dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        if (dto.getUsername() != null) {
            user.setUsername(dto.getUsername());
        }

        if (dto.getRole() != null) {
            user.setRole(dto.getRole().toUpperCase());
        }

        User updatedUser = userRepository.save(user);

        return new UserResponseDTO(
                updatedUser.getUserId(),
                updatedUser.getUsername(),
                updatedUser.getRole()
        );
    }

    @Override
    public void deactivateUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        user.setActive(false);
        userRepository.save(user);
    }
}

