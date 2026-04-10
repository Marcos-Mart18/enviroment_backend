package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.CourseAssignment;

public class CourseAssignmentMapper {
    
    public static CourseAssignment toDomain(CourseAssignmentEntity entity) {
        if (entity == null) return null;
        return CourseAssignment.builder()
                .idCourseAssignment(entity.getIdCourseAssignment())
                .idCourse(entity.getIdCourse())
                .idTeacher(entity.getIdTeacher())
                .idGroup(entity.getIdGroup())
                .idAcademicSpace(entity.getIdAcademicSpace())
                .totalHours(entity.getTotalHours())
                .assignedHours(entity.getAssignedHours())
                .isSplittable(entity.getIsSplittable())
                .splitHours(entity.getSplitHours())
                .priority(entity.getPriority())
                .isAssigned(entity.getIsAssigned())
                .assignedAt(entity.getAssignedAt())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
    
    public static CourseAssignmentEntity toEntity(CourseAssignment domain) {
        if (domain == null) return null;
        return CourseAssignmentEntity.builder()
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
                .isActive(true)
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}