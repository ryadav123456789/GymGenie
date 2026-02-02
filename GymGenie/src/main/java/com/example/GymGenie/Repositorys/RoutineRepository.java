package com.example.GymGenie.Repositorys;

import com.example.GymGenie.Models.Routine;
import com.example.GymGenie.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface RoutineRepository extends JpaRepository<Routine, Long> {


    @Query("""
        SELECT r FROM Routine r
        WHERE r.createdAt = :date
        AND (
            EXISTS (
                SELECT 1 FROM UserWorkout uw
                WHERE uw.routine = r
                AND uw.user = :user
            )
            OR
            EXISTS (
                SELECT 1 FROM UserMeals um
                WHERE um.routine = r
                AND um.user = :user
            )
        )
    """)
    Optional<Routine> findByUserAndDate(
            @Param("user") User user,
            @Param("date") LocalDate date
    );


}

