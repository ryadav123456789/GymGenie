package com.example.GymGenie.Dtos;

import com.example.GymGenie.Models.Meals;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddRoutineDto {
    private LocalDateTime dateTime;
    private List<Integer> meals;
    private List<TaskDto> tasks;


}
