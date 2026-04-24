package ma.local.task_habit_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class TaskHabitTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskHabitTrackerApplication.class, args);
	}

}
