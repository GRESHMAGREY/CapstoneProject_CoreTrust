package com.learn.auth_service.service;

import com.learn.auth_service.dto.LoginResponseDTO;
import com.learn.auth_service.dto.UserResponseDTO;
import com.learn.auth_service.model.User;

public interface AuthService {

	UserResponseDTO register(User user, String confirmPassword);

    LoginResponseDTO login(String username, String password);

    UserResponseDTO registerAdmin(String username, String password);
}

