package com.jsp.messmang.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jsp.messmang.entity.AttendanceEntity;
import com.jsp.messmang.service.AttendanceService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/attendance")
public class AttendanceController {

	@Autowired
	private AttendanceService attendanceService;

	// Mark Attendance
	@PostMapping("/markAttendance")
	public AttendanceEntity markAttendance(@RequestParam Long userId,
			@RequestParam Long mealId) {

		return attendanceService.markAttendance(userId, mealId);
	}

	// Get All Attendance
	@GetMapping("/getAllAttendance")
	public List<AttendanceEntity> getAllAttendance() {

		return attendanceService.getAllAttendance();
	}

	// Get Attendance By Id
	@GetMapping("/getAttendanceById/{id}")
	public AttendanceEntity getAttendanceById(@PathVariable Long id) {

		return attendanceService.getAttendanceById(id);
	}

	// Get Attendance By User
	@GetMapping("/getAttendanceByUser/{userId}")
	public List<AttendanceEntity> getAttendanceByUser(@PathVariable Long userId) {

		return attendanceService.getAttendanceByUser(userId);
	}

	// Get Attendance By Meal
	@GetMapping("/getAttendanceByMeal/{mealId}")
	public List<AttendanceEntity> getAttendanceByMeal(@PathVariable Long mealId) {

		return attendanceService.getAttendanceByMeal(mealId);
	}

	// Get Today's Attendance
	@GetMapping("/getTodayAttendance")
	public List<AttendanceEntity> getTodayAttendance() {

		return attendanceService.getTodayAttendance();
	}

	// Delete Attendance
	@DeleteMapping("/deleteAttendance/{id}")
	public String deleteAttendance(@PathVariable Long id) {

		return attendanceService.deleteAttendance(id);
	}

}