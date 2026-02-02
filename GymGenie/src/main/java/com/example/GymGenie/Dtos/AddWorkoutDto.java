package com.example.GymGenie.Dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddWorkoutDto {
    private String workoutName;
    private int burnCalories;
}
