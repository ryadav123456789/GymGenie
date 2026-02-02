package com.example.GymGenie.Services;

import com.example.GymGenie.Dtos.AddRoutineDto;
import com.example.GymGenie.Models.*;
import com.example.GymGenie.Repositorys.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private MealsRepository mealsRepository;
    @Autowired
    private WorkoutRepository workoutRepository;
    @Autowired
    private UserWorkoutRepository userWorkoutRepository;
    @Autowired
    private UserMealsRepository userMealsRepository;
    @Autowired
    private  RoutineRepository routineRepository;
    @Transactional
    public List<Meals> getAllMeals() {
        String email =
                SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new  RuntimeException("User not found"));
        if(!user.isLogin()){
            throw new RuntimeException("user is not login");
        }
        return mealsRepository.findAll();
    }

    @Transactional
    public List<Workout> getAllWorkout() {
        String email =
                SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new  RuntimeException("user not found"));
        if(!user.isLogin()){
            throw new RuntimeException("user is not login");
        }
        return workoutRepository.findAll();
    }

    public String addRoutine(AddRoutineDto addRoutineDto) {
        String email =
                SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new  RuntimeException("user not found"));
        if(!user.isLogin()){
            throw new RuntimeException("user is not login");
        }

        Routine routine = new Routine();
        LocalDate createdAt = addRoutineDto.getDateTime().toLocalDate();
        System.out.println(createdAt);
        Routine routine1=routineRepository.findByUserAndDate(user,createdAt).orElse(null);
        System.out.println(routine1);
        if(routine1!=null){
            throw new RuntimeException("Routine already exists");
        }
        routine.setCreatedAt(createdAt);
        List<UserMeals>userMealsList=addRoutineDto.getMeals().stream().map((mealId)->{
            Meals meals = mealsRepository.findById(mealId).orElseThrow(()->
                    new  RuntimeException("meals not found"));
            UserMeals  userMeals = new UserMeals();
            userMeals.setRoutine(routine);
            userMeals.setMeals(meals);
            userMeals.setUser(user);
            return  userMeals;
        }).toList();
        routine.setUserMeals(userMealsList);

        List<UserWorkout>userWorkoutList=addRoutineDto.getTasks().stream().map((task)->{
            Workout workout = workoutRepository.findById(task.getId()).orElseThrow(()->
                    new  RuntimeException("task not found"));
            UserWorkout  userWorkout = new UserWorkout();
            userWorkout.setRoutine(routine);
            userWorkout.setWorkout(workout);
            userWorkout.setTime(task.getTime());
            userWorkout.setUser(user);
            return  userWorkout;
        }).toList();
        routine.setUserWorkout(userWorkoutList);
        routineRepository.save(routine);
        return "Successfully added routine";
    }
}
