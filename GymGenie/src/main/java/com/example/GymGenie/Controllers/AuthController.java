package com.example.GymGenie.Controllers;


import com.example.GymGenie.Dtos.JwtResponse;
import com.example.GymGenie.Dtos.LoginRequest;
import com.example.GymGenie.Dtos.RefreshRequest;
import com.example.GymGenie.Dtos.RegisterDto;
import com.example.GymGenie.Services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor

public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            JwtResponse jwtResponse= authService.login(request);
            return ResponseEntity.status(200).body(jwtResponse);
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?>register(@RequestBody RegisterDto registerDto) {
//        System.out.println(registerDto);
        try {
            String response=authService.regester(registerDto);
            if(response.equals("Email already in use")){
                return ResponseEntity.status(409).body(response);
            }
            return ResponseEntity.status(201).body(response);
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");
        }
    }
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest request) {
        try {
            String refreshToken = authService.refresh(request.getRefreshToken());
            return ResponseEntity.ok(refreshToken);
        }
       catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
       }
    }

}
