package ma.local.task_habit_tracker.domain.entity;
import ma.local.task_habit_tracker.domain.enums.Priority;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import ma.local.task_habit_tracker.domain.enums.TaskStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private LocalDateTime dueDate;
    private LocalDateTime createdAt;

    @ManyToOne
    private User user;
}
