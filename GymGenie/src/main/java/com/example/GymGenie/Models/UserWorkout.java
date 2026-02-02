package com.example.GymGenie.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Setter
@Getter
@Entity
public class UserWorkout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Workout workout;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime Time;
    @ManyToOne

    @JoinColumn(name = "routine_id")
    private Routine routine;

}
