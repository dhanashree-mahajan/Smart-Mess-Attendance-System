package com.jsp.messmang.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.messmang.dto.LoginDto;
import com.jsp.messmang.entity.UserEntity;
import com.jsp.messmang.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	// Register User
	public UserEntity registerUser(UserEntity user) {

		if (userRepository.findByEmail(user.getEmail()).isPresent()) {
			throw new RuntimeException("Email already exists");
		}

		if (userRepository.findByPhone(user.getPhone()).isPresent()) {
			throw new RuntimeException("Phone number already exists");
		}

		// Every new registered user will be USER
		user.setRole("USER");

		user.setCreatedAt(LocalDateTime.now());

		return userRepository.save(user);
	}

	// Get All Users
	public List<UserEntity> getAllUsers() {
		return userRepository.findAll();
	}

	// Get User By Id
	public UserEntity getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}
	
	public UserEntity updateUser(Long id, UserEntity user) {

		UserEntity existingUser = userRepository.findById(id).orElse(null);

		if (existingUser != null) {
			existingUser.setName(user.getName());
			existingUser.setEmail(user.getEmail());
			existingUser.setPassword(user.getPassword());
			existingUser.setPhone(user.getPhone());
			existingUser.setRole(user.getRole());

			return userRepository.save(existingUser);
		}

		return null;
	}
	
	public String deleteUser(Long id) {

		if (userRepository.existsById(id)) {
			userRepository.deleteById(id);
			return "User Deleted Successfully";
		}

		return "User Not Found";
	}
	
	
	public UserEntity loginUser(LoginDto loginDto) {

		UserEntity user = userRepository.findByEmail(loginDto.getEmail()).orElse(null);

		if (user != null && user.getPassword().equals(loginDto.getPassword())) {
			return user;
		}

		return null;
	}
	
	
	
	
	
	
	
	

}