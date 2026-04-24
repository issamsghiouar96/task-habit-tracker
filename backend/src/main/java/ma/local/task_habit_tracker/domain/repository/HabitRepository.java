package ma.local.task_habit_tracker.domain.repository;

import ma.local.task_habit_tracker.domain.entity.Habit;
import ma.local.task_habit_tracker.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HabitRepository extends JpaRepository<Habit, Long> {
    List<Habit> findByUser(User user);
    Optional<Habit> findByIdAndUser(Long id, User user);
}
