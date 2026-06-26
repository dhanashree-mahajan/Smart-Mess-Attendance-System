package com.jsp.messmang.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jsp.messmang.entity.MealEntity;
import com.jsp.messmang.service.MealService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/meals")
public class MealController {

	@Autowired
	private MealService mealService;

	@PostMapping("/addMeal")
	public MealEntity addMeal(@Valid @RequestBody MealEntity meal) {

		return mealService.addMeal(meal);
	}

	@GetMapping("/getAllMeals")
	public List<MealEntity> getAllMeals() {

		return mealService.getAllMeals();
	}

	@GetMapping("/getMealById/{id}")
	public MealEntity getMealById(@PathVariable Long id) {

		return mealService.getMealById(id);
	}

	@PutMapping("/updateMeal/{id}")
	public MealEntity updateMeal(@PathVariable Long id, @RequestBody MealEntity meal) {

		return mealService.updateMeal(id, meal);
	}

	@DeleteMapping("/deleteMeal/{id}")
	public String deleteMeal(@PathVariable Long id) {

		return mealService.deleteMeal(id);
	}

}