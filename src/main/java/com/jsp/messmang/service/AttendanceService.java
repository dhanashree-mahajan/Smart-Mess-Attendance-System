package com.jsp.messmang.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.messmang.entity.AttendanceEntity;
import com.jsp.messmang.entity.MealEntity;
import com.jsp.messmang.entity.UserEntity;
import com.jsp.messmang.repository.AttendanceRepository;
import com.jsp.messmang.repository.MealRepository;
import com.jsp.messmang.repository.UserRepository;

@Service
public class AttendanceService {

	@Autowired
	private AttendanceRepository attendanceRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private MealRepository mealRepository;

	// Mark Attendance
	public AttendanceEntity markAttendance(Long userId, Long mealId) {

		UserEntity user = userRepository.findById(userId).orElse(null);
		MealEntity meal = mealRepository.findById(mealId).orElse(null);

		if (user == null || meal == null) {
			return null;
		}

		if (attendanceRepository.findByUserIdAndMealId(userId, mealId).isPresent()) {
			throw new RuntimeException("Attendance already marked");
		}

		AttendanceEntity attendance = new AttendanceEntity();

		attendance.setAttendanceDate(LocalDate.now());
		attendance.setAttendanceTime(LocalTime.now());
		attendance.setStatus("Present");
		attendance.setUser(user);
		attendance.setMeal(meal);

		return attendanceRepository.save(attendance);
	}

	// Get All Attendance
	public List<AttendanceEntity> getAllAttendance() {
		return attendanceRepository.findAll();
	}

	// Get Attendance By Id
	public AttendanceEntity getAttendanceById(Long id) {
		return attendanceRepository.findById(id).orElse(null);
	}

	// Get Attendance By User
	public List<AttendanceEntity> getAttendanceByUser(Long userId) {
		return attendanceRepository.findByUserId(userId);
	}

	// Get Attendance By Meal
	public List<AttendanceEntity> getAttendanceByMeal(Long mealId) {
		return attendanceRepository.findByMealId(mealId);
	}

	// Get Today's Attendance
	public List<AttendanceEntity> getTodayAttendance() {
		return attendanceRepository.findByAttendanceDate(LocalDate.now());
	}

	// Delete Attendance
	public String deleteAttendance(Long id) {

		if (attendanceRepository.existsById(id)) {
			attendanceRepository.deleteById(id);
			return "Attendance Deleted Successfully";
		}

		return "Attendance Not Found";
	}

}