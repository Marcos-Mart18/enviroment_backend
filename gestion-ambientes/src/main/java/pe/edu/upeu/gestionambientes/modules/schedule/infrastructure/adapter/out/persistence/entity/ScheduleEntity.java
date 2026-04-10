package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Entity
@Table(name = "schedule")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_schedule")
    private Long idSchedule;
    
    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;
    
    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;
    
    @Column(name = "is_active")
    private Boolean isActive;
    
    @Column(name = "is_locked")
    private Boolean isLocked;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "id_type_hour")
    private Long idTypeHour;
    
    @Column(name = "id_academic_space", nullable = false)
    private Long idAcademicSpace;
    
    @Column(name = "id_week_day", nullable = false)
    private Long idWeekDay;
    
    @Column(name = "id_course_assignment", nullable = false)
    private Long idCourseAssignment;
    
    @ManyToOne
    @JoinColumn(name = "id_course_assignment", insertable = false, updatable = false)
    private CourseAssignmentEntity courseAssignment;
}