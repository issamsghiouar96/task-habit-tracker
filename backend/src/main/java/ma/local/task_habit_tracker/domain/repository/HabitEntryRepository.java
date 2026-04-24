package ma.local.task_habit_tracker.domain.repository;

import ma.local.task_habit_tracker.domain.entity.HabitEntry;
import org.springframework.data.jpa.repository.JpaRepository;


public interface HabitEntryRepository extends JpaRepository<HabitEntry, Long> {

}
