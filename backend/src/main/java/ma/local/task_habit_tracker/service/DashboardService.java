package ma.local.task_habit_tracker.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.domain.enums.TaskStatus;
import ma.local.task_habit_tracker.domain.repository.HabitRepository;
import ma.local.task_habit_tracker.domain.repository.TaskRepository;
import ma.local.task_habit_tracker.dto.response.DashboardStatsResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DashboardService {
    private final TaskRepository taskRepository;
    private final HabitRepository habitRepository;

    @Cacheable(value="dashboardStats", key="#user.id")
    public DashboardStatsResponse getStats(User user) {
        log.info("Fetching dashboard stats from database for userId={}", user.getId());

        long totalTasks = taskRepository.findByUser(user).size();

        long completedTasks = taskRepository.findByUser(user)
                .stream()
                .filter(task -> task.getStatus() == TaskStatus.COMPLETED)
                .count();

        long pendingTasks = totalTasks - completedTasks;

        long totalHabits = habitRepository.findByUser(user).size();

        return new DashboardStatsResponse(
                totalTasks,
                completedTasks,
                pendingTasks,
                totalHabits
        );
    }
}
