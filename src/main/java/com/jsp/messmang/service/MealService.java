package com.jsp.messmang.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.messmang.entity.MealEntity;
import com.jsp.messmang.repository.MealRepository;

@Service
public class MealService {

	@Autowired
	private MealRepository mealRepository;

	// Add Meal
	public MealEntity addMeal(MealEntity meal) {
		return mealRepository.save(meal);
	}

	// Get All Meals
	public List<MealEntity> getAllMeals() {
		return mealRepository.findAll();
	}

	// Get Meal By Id
	public MealEntity getMealById(Long id) {
		return mealRepository.findById(id).orElse(null);
	}

	// Update Meal
	public MealEntity updateMeal(Long id, MealEntity meal) {

		MealEntity existingMeal = mealRepository.findById(id).orElse(null);

		if (existingMeal != null) {

			existingMeal.setMealName(meal.getMealName());
			existingMeal.setMealDate(meal.getMealDate());
			existingMeal.setStartTime(meal.getStartTime());
			existingMeal.setEndTime(meal.getEndTime());
			existingMeal.setStatus(meal.getStatus());

			return mealRepository.save(existingMeal);
		}

		return null;
	}

	// Delete Meal
	public String deleteMeal(Long id) {

		if (mealRepository.existsById(id)) {

			mealRepository.deleteById(id);

			return "Meal Deleted Successfully";
		}

		return "Meal Not Found";
	}

}