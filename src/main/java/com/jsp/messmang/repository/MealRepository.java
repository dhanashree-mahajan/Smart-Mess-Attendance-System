package com.jsp.messmang.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.messmang.entity.MealEntity;

public interface MealRepository extends JpaRepository<MealEntity, Long> {

}