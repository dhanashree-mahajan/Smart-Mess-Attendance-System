package com.jsp.messmang.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.messmang.entity.AttendanceEntity;

public interface AttendanceRepository extends JpaRepository<AttendanceEntity, Long> {

	Optional<AttendanceEntity> findByUserIdAndMealId(Long userId, Long mealId);

	List<AttendanceEntity> findByUserId(Long userId);

	List<AttendanceEntity> findByMealId(Long mealId);

	List<AttendanceEntity> findByAttendanceDate(LocalDate attendanceDate);

}