package ma.local.task_habit_tracker.controller;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.dto.response.DashboardStatsResponse;
import ma.local.task_habit_tracker.service.DashboardService;
import ma.local.task_habit_tracker.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;
    private final UserService userService;

    @GetMapping("/stats")
    public DashboardStatsResponse stats(Authentication authentication) {
        User user = userService.getAuthenticatedUser(authentication);
        return dashboardService.getStats(user);
    }
}
