package com.example.GymGenie.Repositorys;

import com.example.GymGenie.Models.UserWorkout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserWorkoutRepository extends JpaRepository<UserWorkout, Long> {
}
