package com.example.GymGenie.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Meals {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;   // e.g. "Oats with Milk"

    @Enumerated(EnumType.STRING)
    private MealType mealType; // BREAKFAST / LUNCH / DINNER

    private int calories;
    private int protein;
    private int carbs;
    private int fats;

}
