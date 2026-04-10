package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseAssignmentResponse {
    
    private Long idCourseAssignment;
    private Long idCourse;
    private Long idTeacher;
    private Long idGroup;
    private Long idAcademicSpace;
    private Integer totalHours;
    private Integer assignedHours;
    private Boolean isSplittable;
    private Integer splitHours;
    private Integer priority;
    private Boolean isAssigned;
    private LocalDateTime assignedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}