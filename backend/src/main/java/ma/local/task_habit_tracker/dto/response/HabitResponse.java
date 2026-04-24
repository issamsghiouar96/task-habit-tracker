package ma.local.task_habit_tracker.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class HabitResponse {
    private Long id;
    private String name;
    private String frequency;
}
