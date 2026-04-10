package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Entity representing a scheduling conflict that could not be resolved.
 * Maps to the schedule_conflict table.
 */
@Entity
@Table(name = "schedule_conflict")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleConflictEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_conflict")
    private Long idConflict;

    @Column(name = "id_course_assignment", nullable = false)
    private Long idCourseAssignment;

    @Column(name = "conflict_type", length = 50, nullable = false)
    private String conflictType;

    @Column(name = "conflict_description", columnDefinition = "TEXT")
    private String conflictDescription;

    @Column(name = "attempted_time")
    private LocalTime attemptedTime;

    @Column(name = "attempted_day")
    private Integer attemptedDay;

    @Column(name = "attempted_space")
    private Long attemptedSpace;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
