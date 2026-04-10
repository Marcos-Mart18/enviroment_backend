package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyWorkDay;

public class FacultyWorkDayMapper {
    
    public static FacultyWorkDay toDomain(FacultyWorkDayEntity entity) {
        if (entity == null) return null;
        return FacultyWorkDay.builder()
                .idWorkDay(entity.getIdWorkDay())
                .idFacultyPolicy(entity.getIdFacultyPolicy())
                .idProfessionalSchool(entity.getIdProfessionalSchool())
                .idWeekDay(entity.getIdWeekDay())
                .isWorkDay(entity.getIsWorkDay())
                .build();
    }
    
    public static FacultyWorkDayEntity toEntity(FacultyWorkDay domain) {
        if (domain == null) return null;
        return FacultyWorkDayEntity.builder()
                .idWorkDay(domain.getIdWorkDay())
                .idFacultyPolicy(domain.getIdFacultyPolicy())
                .idProfessionalSchool(domain.getIdProfessionalSchool())
                .idWeekDay(domain.getIdWeekDay())
                .isWorkDay(domain.getIsWorkDay())
                .build();
    }
}