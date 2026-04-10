package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseAssignmentRequest {
    
    @NotNull(message = "Course ID is required")
    private Long idCourse;
    
    @NotNull(message = "Teacher ID is required")
    private Long idTeacher;
    
    @NotNull(message = "Group ID is required")
    private Long idGroup;
    
    private Long idAcademicSpace;
    
    @NotNull(message = "Total hours is required")
    private Integer totalHours;
    
    private Integer assignedHours;
    
    private Boolean isSplittable;
    
    private Integer splitHours;
    
    private Integer priority;
    
    private Boolean isAssigned;
}