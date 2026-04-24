package ma.local.task_habit_tracker.service;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.Task;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.domain.enums.Priority;
import ma.local.task_habit_tracker.domain.enums.TaskStatus;
import ma.local.task_habit_tracker.domain.repository.TaskRepository;
import ma.local.task_habit_tracker.dto.request.TaskRequest;
import ma.local.task_habit_tracker.exception.BadRequestException;
import ma.local.task_habit_tracker.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.CacheEvict;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    @CacheEvict(value = "dashboardStats", key = "#user.id")
    public Task create(TaskRequest req, User user) {
        try {
            Task task = Task.builder()
                    .title(req.getTitle())
                    .description(req.getDescription())
                    .priority(Priority.valueOf(req.getPriority()))
                    .status(TaskStatus.PENDING)
                    .createdAt(LocalDateTime.now())
                    .user(user)
                    .build();
            return taskRepository.save(task);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid priority value");
        }
    }

    public List<Task> getAll(User user) {
        return taskRepository.findByUser(user);
    }

    public Task getById(Long id, User user) {
        return taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    }

    @CacheEvict(value = "dashboardStats", key = "#user.id")
    public Task update(Long id, TaskRequest req, User user) {
        Task task = getById(id, user);

        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());

        try {
            task.setPriority(Priority.valueOf(req.getPriority().toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid priority value");
        }

        return taskRepository.save(task);
    }

    @CacheEvict(value = "dashboardStats", key = "#user.id")
    public void delete(Long id, User user) {
        Task task = getById(id, user);
        taskRepository.delete(task);
    }

    @CacheEvict(value = "dashboardStats", key = "#user.id")
    public Task markComplete(Long id, User user) {
        Task task = getById(id, user);
        task.setStatus(TaskStatus.COMPLETED);
        return taskRepository.save(task);
    }
}
