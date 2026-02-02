package com.example.GymGenie.Services;


import com.example.GymGenie.Dtos.JwtResponse;
import com.example.GymGenie.Dtos.LoginRequest;
import com.example.GymGenie.Dtos.RegisterDto;
import com.example.GymGenie.Models.Role;
import com.example.GymGenie.Models.User;
import com.example.GymGenie.Repositorys.UserRepository;
import com.example.GymGenie.Security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public JwtResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        user.setLogin(true);
        userRepository.save(user);
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        JwtResponse res=new JwtResponse();

        res.setAccessToken(accessToken);
        res.setRefreshToken(refreshToken);
        res.setName(user.getName());
        res.setEmail(user.getEmail());
        res.setHeight(user.getHeight());
        res.setWeight(user.getWeight());
        res.setGender(user.getGender());
        res.setAge(user.getAge());
        res.setRole(user.getRole());
        res.setPhone(user.getPhoneNumber());
        res.setFitnessLevel(user.getFitnessLevel());

        return res;
    }

    public String  refresh(String refreshToken) {

        String email = jwtService.extractEmail(refreshToken);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
        if(!user.isLogin()) {
            throw new RuntimeException("Invalid refresh token");
        }
        return jwtService.generateAccessToken(user);
    }

    public String regester(RegisterDto registerDto) {
        User user =userRepository.findByEmail(registerDto.getEmail()).orElse(null);
        if (user != null) {
            return "Email already in use";
        }
        User user2 = User.builder().
                email(registerDto.getEmail()).
                name(registerDto.getName())
                .height(registerDto.getHeight())
                .gender(registerDto.getGender())
                .weight(registerDto.getWeight())
                .age(registerDto.getAge())
                .fitnessLevel(registerDto.getFitnessLevel())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .phoneNumber(registerDto.getPhone())
                .role(Role.ROLE_USER)
                .isLogin(false)
                .build();
        userRepository.save(user2);
        return jwtService.generateAccessToken(user2);
    }
}
