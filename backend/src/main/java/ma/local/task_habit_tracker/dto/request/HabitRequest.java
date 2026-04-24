package ma.local.task_habit_tracker.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HabitRequest {
    private String name;
    private String frequency;
}
