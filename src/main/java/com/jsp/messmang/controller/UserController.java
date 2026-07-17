package com.jsp.messmang.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jsp.messmang.dto.LoginDto;
import com.jsp.messmang.entity.UserEntity;
import com.jsp.messmang.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/register")
	public UserEntity registerUser(@Valid @RequestBody UserEntity user) {
	    return userService.registerUser(user);
	}

	// Get All Users
	@GetMapping("/getAllUsers")
	public List<UserEntity> getAllUsers() {
		return userService.getAllUsers();
	}

	// Get User By Id
	@GetMapping("/getUserById/{id}")
	public UserEntity getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}
	
	@PutMapping("/updateUser/{id}")
	public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) {

		return userService.updateUser(id, user);

	}
	@DeleteMapping("/deleteUser/{id}")
	public String deleteUser(@PathVariable Long id) {

		return userService.deleteUser(id);

	}
	
	@PostMapping("/login")
	public UserEntity loginUser(@RequestBody LoginDto loginDto) {

		return userService.loginUser(loginDto);

	}

}