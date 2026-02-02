package com.example.GymGenie.Services;

import com.example.GymGenie.Dtos.AddMeal;
import com.example.GymGenie.Dtos.AddWorkoutDto;
import com.example.GymGenie.Models.Meals;
import com.example.GymGenie.Models.User;
import com.example.GymGenie.Models.Workout;
import com.example.GymGenie.Repositorys.MealsRepository;
import com.example.GymGenie.Repositorys.UserRepository;
import com.example.GymGenie.Repositorys.WorkoutRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
    @Autowired
    private WorkoutRepository workoutRepository;
    @Autowired
    private final  MealsRepository mealsRepository;
    @Autowired
    private UserRepository userRepository;
    @Transactional

    public void addWorkouts(List<AddWorkoutDto> workouts) {
        String email =
                SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new  RuntimeException(" Admin not found"));
        if(!user.isLogin()){
            throw new RuntimeException("Admin is not login");
        }
        for(AddWorkoutDto workoutdto : workouts){

            Workout workout=workoutRepository.findByName(workoutdto.getWorkoutName()).orElse(null);
            if(workout!=null){
                throw  new RuntimeException("Work out already created");
            }
            Workout workout1=new Workout();
            workout1.setBurnCalories(workoutdto.getBurnCalories());
            workout1.setName(workoutdto.getWorkoutName());
            workoutRepository.save(workout1);
            return;
        }
    }

    public void addMeals(List<AddMeal> addMeals) {
        String email =
                SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new  RuntimeException(" Admin not found"));
        if(!user.isLogin()){
            throw new RuntimeException("Admin is not login");
        }
        for(AddMeal addMeal : addMeals){

            Meals meal=mealsRepository.findByName(addMeal.getMealName()).orElse(null);
            if(meal!=null){
                throw  new RuntimeException("meal out already created");
            }
           Meals meal1=new Meals();
            meal1.setName(addMeal.getMealName());
            meal1.setMealType(addMeal.getMealType());
            meal1.setCalories(addMeal.getCalories());
            meal1.setFats(addMeal.getFats());
            meal1.setCarbs(addMeal.getCarbs());
            meal1.setFats(addMeal.getFats());
            meal1.setProtein(addMeal.getProtein());
            mealsRepository.save(meal1);
            return;
        }
    }
}
