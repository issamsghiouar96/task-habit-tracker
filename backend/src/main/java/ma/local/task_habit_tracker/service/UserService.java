package ma.local.task_habit_tracker.service;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.exception.ResourceNotFoundException;
import ma.local.task_habit_tracker.domain.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getAuthenticatedUser(Authentication authentication) {
        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
    }
}