package com.learn.user_service.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.user_service.dto.AdminProfileRequestDTO;
import com.learn.user_service.model.Admin;
import com.learn.user_service.model.User;
import com.learn.user_service.repository.AdminRepository;
import com.learn.user_service.repository.UserRepository;

@RestController
@RequestMapping("users/admin/profile")
public class AdminProfileController {

	private final AdminRepository adminRepository;
	private final UserRepository userRepository;

	public AdminProfileController(AdminRepository adminRepository, UserRepository userRepository) {
		this.adminRepository = adminRepository;
		this.userRepository = userRepository;
	}

	// CREATE ADMIN PROFILE (POST)
	@PostMapping
	public Admin createAdminProfile(@RequestBody AdminProfileRequestDTO dto) {

		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		if (adminRepository.findByUser(user).isPresent()) {
			throw new RuntimeException("Admin profile already exists");
		}

		Admin admin = new Admin();
		admin.setUser(user);
		admin.setFullName(dto.getFullName());
		admin.setEmail(dto.getEmail());
		admin.setPhoneNumber(dto.getPhoneNumber());
		admin.setAddress(dto.getAddress());

		return adminRepository.save(admin);
	}

	// VIEW ADMIN PROFILE (GET)
	@GetMapping
	public Admin getAdminProfile() {

		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		return adminRepository.findByUser(user).orElseThrow(() -> new RuntimeException("Admin profile not found"));
	}

	// UPDATE ADMIN PROFILE (PUT)
	@PutMapping
	public Admin updateAdminProfile(@RequestBody AdminProfileRequestDTO dto) {

		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		Admin admin = adminRepository.findByUser(user)
				.orElseThrow(() -> new RuntimeException("Admin profile not found"));

		admin.setFullName(dto.getFullName());
		admin.setEmail(dto.getEmail());
		admin.setPhoneNumber(dto.getPhoneNumber());
		admin.setAddress(dto.getAddress());

		return adminRepository.save(admin);
	}
}
