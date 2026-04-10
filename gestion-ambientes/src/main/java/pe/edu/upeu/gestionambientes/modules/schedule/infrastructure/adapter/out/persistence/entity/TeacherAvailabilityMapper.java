package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TeacherAvailability;

public class TeacherAvailabilityMapper {
    
    public static TeacherAvailability toDomain(TeacherAvailabilityEntity entity) {
        if (entity == null) return null;
        return TeacherAvailability.builder()
                .idAvailability(entity.getIdAvailability())
                .idTeacher(entity.getIdTeacher())
                .idWeekDay(entity.getIdWeekDay())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .isAvailable(entity.getIsAvailable())
                .build();
    }
    
    public static TeacherAvailabilityEntity toEntity(TeacherAvailability domain) {
        if (domain == null) return null;
        return TeacherAvailabilityEntity.builder()
                .idAvailability(domain.getIdAvailability())
                .idTeacher(domain.getIdTeacher())
                .idWeekDay(domain.getIdWeekDay())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .isAvailable(domain.getIsAvailable())
                .build();
    }
}