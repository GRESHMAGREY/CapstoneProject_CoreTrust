package com.learn.auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.auth_service.dto.AdminRegisterRequestDTO;
import com.learn.auth_service.dto.LoginRequestDTO;
import com.learn.auth_service.dto.LoginResponseDTO;
import com.learn.auth_service.dto.RegisterRequestDTO;
import com.learn.auth_service.dto.UserResponseDTO;
import com.learn.auth_service.exception.UnauthorizedException;
import com.learn.auth_service.model.User;
import com.learn.auth_service.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // CUSTOMER REGISTER
    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody RegisterRequestDTO request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        return authService.register(user, request.getConfirmPassword());
    }


    // LOGIN
    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {
        return authService.login(
                request.getUsername(),
                request.getPassword()
        );
    }

    @PostMapping("/register-admin")
    public UserResponseDTO registerAdmin(
            @RequestBody AdminRegisterRequestDTO request
    ) {

        if (!"ADMIN@123".equals(request.getSecretKey())) {
            throw new UnauthorizedException("Invalid admin secret key");
        }

        return authService.registerAdmin(
                request.getUsername(),
                request.getPassword()
        );
    }
}

