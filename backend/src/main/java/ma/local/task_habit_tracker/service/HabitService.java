package ma.local.task_habit_tracker.service;

import lombok.RequiredArgsConstructor;
import ma.local.task_habit_tracker.domain.entity.Habit;
import ma.local.task_habit_tracker.domain.entity.User;
import ma.local.task_habit_tracker.domain.enums.HabitFrequency;
import ma.local.task_habit_tracker.domain.repository.HabitRepository;
import ma.local.task_habit_tracker.dto.request.HabitRequest;
import ma.local.task_habit_tracker.exception.BadRequestException;
import ma.local.task_habit_tracker.exception.ResourceNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitService {
    private final HabitRepository habitRepository;

    @CacheEvict(value = "dashboardStats", key = "#user.id")
    public Habit create(HabitRequest req, User user) {
        try {
            Habit habit = Habit.builder()
                    .name(req.getName())
                    .frequency(HabitFrequency.valueOf(req.getFrequency()))
                    .createdAt(LocalDateTime.now())
                    .user(user)
                    .build();
            return habitRepository.save(habit);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid frequency value");
        }
    }

    public List<Habit> getAll(User user) {
        return habitRepository.findByUser(user);
    }

    public Habit getById(Long id, User user) {
        return habitRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Habit not found"));
    }

    @CacheEvict(value = "dashboardStats", key = "#user.id")
    public void delete(Long id, User user) {
        Habit habit = getById(id, user);
        habitRepository.delete(habit);
    }
}
