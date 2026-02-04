package com.learn.auth_service.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.learn.auth_service.dto.LoginResponseDTO;
import com.learn.auth_service.dto.UserResponseDTO;
import com.learn.auth_service.exception.ResourceNotFoundException;
import com.learn.auth_service.exception.UnauthorizedException;
import com.learn.auth_service.model.User;
import com.learn.auth_service.repository.UserRepository;
import com.learn.auth_service.security.JwtUtil;
import com.learn.auth_service.service.AuthService;
import com.learn.auth_service.util.PasswordValidator;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private JwtUtil jwtUtil;

	// CUSTOMER REGISTER
	@Override
	public UserResponseDTO register(User user, String confirmPassword) {

		if (!user.getPassword().equals(confirmPassword)) {
			throw new IllegalArgumentException("Passwords do not match");
		}

		if (!PasswordValidator.isValid(user.getPassword())) {
			throw new IllegalArgumentException(
					"Password must contain at least one letter, one number, one special character and be minimum 6 characters");
		}

		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("CUSTOMER");

		User savedUser = userRepository.save(user);

		return new UserResponseDTO(savedUser.getUserId(), savedUser.getUsername(), savedUser.getRole());
	}

	// LOGIN
	@Override
	public LoginResponseDTO login(String username, String password) {

		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		if (!passwordEncoder.matches(password, user.getPassword())) {
			throw new UnauthorizedException("Invalid password");
		}

		String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

		return new LoginResponseDTO(token, user.getUsername(), user.getRole(), user.getUserId());
	}

	@Override
	public UserResponseDTO registerAdmin(String username, String password) {

		User admin = new User();
		admin.setUsername(username);
		admin.setPassword(passwordEncoder.encode(password));
		admin.setRole("ADMIN");

		User savedAdmin = userRepository.save(admin);

		return new UserResponseDTO(savedAdmin.getUserId(), savedAdmin.getUsername(), savedAdmin.getRole());
	}

}
