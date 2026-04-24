package ma.local.task_habit_tracker.controller;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.Task;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.dto.request.TaskRequest;
import ma.local.task_habit_tracker.service.TaskService;
import ma.local.task_habit_tracker.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    private final UserService userService;

    @PostMapping
    public Task create(@RequestBody TaskRequest request, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return taskService.create(request, user);
    }

    @GetMapping
    public List<Task> getAll(Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return taskService.getAll(user);
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return taskService.getById(id, user);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id,
                       @RequestBody TaskRequest request,
                       Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return taskService.update(id, request, user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        taskService.delete(id, user);
    }

    @PatchMapping("/{id}/complete")
    public Task complete(@PathVariable Long id, Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return taskService.markComplete(id, user);
    }
}
