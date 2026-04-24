package ma.local.task_habit_tracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DashboardStatsResponse {
    private long totalTasks;
    private long completedTasks;
    private long pendingTasks;
    private long totalHabits;
}
