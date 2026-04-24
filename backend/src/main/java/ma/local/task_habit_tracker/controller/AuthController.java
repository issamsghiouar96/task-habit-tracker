package ma.local.task_habit_tracker.controller;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.dto.request.LoginRequest;
import ma.local.task_habit_tracker.dto.request.RegisterRequest;
import ma.local.task_habit_tracker.dto.response.AuthResponse;
import ma.local.task_habit_tracker.security.JwtService;
import ma.local.task_habit_tracker.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
