package ma.local.task_habit_tracker.domain.repository;

import ma.local.task_habit_tracker.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import ma.local.task_habit_tracker.domain.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository  <Task, Long> {
    List<Task> findByUser(User user);
    Optional<Task> findByIdAndUser(Long id, User user);
}
