package com.example.GymGenie.Dtos;

import com.example.GymGenie.Models.FitnessLevel;
import com.example.GymGenie.Models.Role;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@ToString
@Builder
public class RegisterDto {
    private String email;
    private String password;
    private String name;
    private Long age;
    private Long height;
    private Long weight;
    private String gender;
    private String phone;
    private FitnessLevel fitnessLevel;
}
