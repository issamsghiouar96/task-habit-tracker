package ma.local.task_habit_tracker.controller;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.Habit;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.dto.request.HabitRequest;
import ma.local.task_habit_tracker.service.HabitService;
import ma.local.task_habit_tracker.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
@RequiredArgsConstructor
public class HabitController {
    private final HabitService habitService;
    private final UserService userService;

    @PostMapping
    public Habit create(@RequestBody HabitRequest request, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return habitService.create(request, user);
    }

    @GetMapping
    public List<Habit> getAll(Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return habitService.getAll(user);
    }

    @GetMapping("/{id}")
    public Habit getById(@PathVariable Long id, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return habitService.getById(id, user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        habitService.delete(id, user);
    }
}
