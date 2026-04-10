package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyPolicy;

public class FacultyPolicyMapper {
    
    public static FacultyPolicy toDomain(FacultyPolicyEntity entity) {
        if (entity == null) return null;
        return FacultyPolicy.builder()
                .idFacultyPolicy(entity.getIdFacultyPolicy())
                .idProfessionalSchool(entity.getIdProfessionalSchool())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .travelMarginMinutes(entity.getTravelMarginMinutes())
                .maxHoursPerDay(entity.getMaxHoursPerDay())
                .maxConsecutiveHours(entity.getMaxConsecutiveHours())
                .allowSplit(entity.getAllowSplit())
                .minHoursAvailableMargin(entity.getMinHoursAvailableMargin())
                .isActive(entity.getIsActive())
                .build();
    }
    
    public static FacultyPolicyEntity toEntity(FacultyPolicy domain) {
        if (domain == null) return null;
        return FacultyPolicyEntity.builder()
                .idFacultyPolicy(domain.getIdFacultyPolicy())
                .idProfessionalSchool(domain.getIdProfessionalSchool())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .travelMarginMinutes(domain.getTravelMarginMinutes())
                .maxHoursPerDay(domain.getMaxHoursPerDay())
                .maxConsecutiveHours(domain.getMaxConsecutiveHours())
                .allowSplit(domain.getAllowSplit())
                .minHoursAvailableMargin(domain.getMinHoursAvailableMargin())
                .isActive(domain.getIsActive())
                .build();
    }
}