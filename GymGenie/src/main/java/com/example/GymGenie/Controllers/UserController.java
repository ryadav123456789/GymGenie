package com.example.GymGenie.Controllers;

import com.example.GymGenie.Dtos.AddRoutineDto;
import com.example.GymGenie.Models.Meals;
import com.example.GymGenie.Models.Workout;
import com.example.GymGenie.Services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController {
    private UserService userService;
    @GetMapping("/all-meals")
    ResponseEntity<?> getAllMeals() {
        try{
            List<Meals> mealsList=userService.getAllMeals();
            return new ResponseEntity<>(mealsList, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/all-workout")
    ResponseEntity<?> getAllWorkout() {
        try{
            List<Workout> workoutList=userService.getAllWorkout();
            return new ResponseEntity<>(workoutList, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/add-routine")
    ResponseEntity<?> addRoutine(@RequestBody AddRoutineDto  addRoutineDto) {
        try {
           String message= userService.addRoutine(addRoutineDto);
           return new ResponseEntity<>(message, HttpStatus.CREATED);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
