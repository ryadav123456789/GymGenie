package com.example.GymGenie.Dtos;

import com.example.GymGenie.Models.MealType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddMeal {
    private String mealName;
    private MealType mealType;
    private int calories;
    private int protein;
    private int carbs;
    private int fats;
}
