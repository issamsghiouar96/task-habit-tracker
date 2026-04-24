package ma.local.task_habit_tracker.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.local.task_habit_tracker.domain.enums.HabitFrequency;

import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Entity
public class Habit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private HabitFrequency frequency;

    private LocalDateTime createdAt;

    @ManyToOne
    private User user;
}
