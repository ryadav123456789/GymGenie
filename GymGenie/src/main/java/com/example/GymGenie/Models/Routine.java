package com.example.GymGenie.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
public class Routine {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private LocalDate createdAt;

    @OneToMany(mappedBy = "routine", cascade = CascadeType.ALL)
    private List<UserWorkout> userWorkout;

    @OneToMany(mappedBy = "routine", cascade = CascadeType.ALL)
    private List<UserMeals> userMeals;

}
