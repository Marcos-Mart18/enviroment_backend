package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "ScheduleCourseAssignment")
@Table(name = "course_assignment")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseAssignmentEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_course_assignment")
    private Long idCourseAssignment;
    
    @Column(name = "id_course")
    private Long idCourse;
    
    @Column(name = "id_teacher")
    private Long idTeacher;
    
    @Column(name = "id_group")
    private Long idGroup;
    
    @Column(name = "id_academic_space")
    private Long idAcademicSpace;
    
    @Column(name = "total_hours", nullable = false)
    private Integer totalHours;
    
    @Column(name = "assigned_hours", nullable = false)
    private Integer assignedHours;
    
    @Column(name = "is_splittable", nullable = false)
    private Boolean isSplittable;
    
    @Column(name = "split_hours")
    private Integer splitHours;
    
    @Column(name = "priority", nullable = false)
    private Integer priority;
    
    @Column(name = "is_assigned", nullable = false)
    private Boolean isAssigned;
    
    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;
    
    @Column(name = "is_active")
    private Boolean isActive;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}