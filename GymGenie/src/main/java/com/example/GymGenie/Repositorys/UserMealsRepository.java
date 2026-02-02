package com.example.GymGenie.Repositorys;

import com.example.GymGenie.Models.UserMeals;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMealsRepository extends JpaRepository<UserMeals, Integer> {
}
