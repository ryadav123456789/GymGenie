package com.example.GymGenie.Controllers;

import com.example.GymGenie.Dtos.AddMeal;
import com.example.GymGenie.Dtos.AddWorkoutDto;
import com.example.GymGenie.Models.Workout;
import com.example.GymGenie.Services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @PostMapping("/add-workouts")
    public ResponseEntity<?> addWorkouts(@RequestBody List<AddWorkoutDto> workouts){
        try{
            adminService.addWorkouts(workouts);
            return ResponseEntity.status(HttpStatus.CREATED).body("workouts added successfully");
        }catch (Exception e){
            return ResponseEntity.badRequest().body("Something went wrong");
        }
    }
    @PostMapping("/add-meals")
    public ResponseEntity<?> addMeals(@RequestBody List<AddMeal> addMeals){
        try{
            adminService.addMeals(addMeals);
            return ResponseEntity.status(HttpStatus.CREATED).body("Meals added successfully");
        }catch (Exception e){
            return ResponseEntity.badRequest().body("Something went wrong");
        }
    }

}
