package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.CourseAssignment;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.CourseAssignmentRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.CourseAssignmentResponse;

@Component
public class CourseAssignmentDtoMapper {
    
    public CourseAssignment toDomain(CourseAssignmentRequest request) {
        return CourseAssignment.builder()
                .idCourse(request.getIdCourse())
                .idTeacher(request.getIdTeacher())
                .idGroup(request.getIdGroup())
                .idAcademicSpace(request.getIdAcademicSpace())
                .totalHours(request.getTotalHours())
                .assignedHours(request.getAssignedHours() != null ? request.getAssignedHours() : 0)
                .isSplittable(request.getIsSplittable())
                .splitHours(request.getSplitHours())
                .priority(request.getPriority())
                .isAssigned(request.getIsAssigned() != null ? request.getIsAssigned() : false)
                .build();
    }
    
    public CourseAssignmentResponse toResponse(CourseAssignment domain) {
        return CourseAssignmentResponse.builder()
                .idCourseAssignment(domain.getIdCourseAssignment())
                .idCourse(domain.getIdCourse())
                .idTeacher(domain.getIdTeacher())
                .idGroup(domain.getIdGroup())
                .idAcademicSpace(domain.getIdAcademicSpace())
                .totalHours(domain.getTotalHours())
                .assignedHours(domain.getAssignedHours())
                .isSplittable(domain.getIsSplittable())
                .splitHours(domain.getSplitHours())
                .priority(domain.getPriority())
                .isAssigned(domain.getIsAssigned())
                .assignedAt(domain.getAssignedAt())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}