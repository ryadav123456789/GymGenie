package com.example.GymGenie.Dtos;

import com.example.GymGenie.Models.FitnessLevel;
import com.example.GymGenie.Models.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JwtResponse {
    private String accessToken;
    private String refreshToken;
    private Role role;
    private String email;
    private String name;
    private Long age;
    private String phone;
    private Long height;
    private Long weight;
    private String gender;
    private FitnessLevel fitnessLevel;
}
