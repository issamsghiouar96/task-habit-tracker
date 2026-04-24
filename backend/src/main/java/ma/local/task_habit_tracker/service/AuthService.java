package ma.local.task_habit_tracker.service;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.domain.enums.Role;
import ma.local.task_habit_tracker.dto.request.*;
import ma.local.task_habit_tracker.dto.response.AuthResponse;
import ma.local.task_habit_tracker.domain.repository.UserRepository;
import ma.local.task_habit_tracker.exception.BadRequestException;
import ma.local.task_habit_tracker.exception.UnauthorizedException;
import ma.local.task_habit_tracker.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email is already in use");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("User not found"));

        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }
}
