package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyWorkDay;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyWorkDayRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyWorkDayResponse;

@Component
public class FacultyWorkDayDtoMapper {
    
    public FacultyWorkDay toDomain(FacultyWorkDayRequest request) {
        return FacultyWorkDay.builder()
                .idFacultyPolicy(request.getIdFacultyPolicy())
                .idProfessionalSchool(request.getIdProfessionalSchool())
                .idWeekDay(request.getIdWeekDay())
                .isWorkDay(request.getIsWorkDay())
                .build();
    }
    
    public FacultyWorkDayResponse toResponse(FacultyWorkDay domain) {
        return FacultyWorkDayResponse.builder()
                .idWorkDay(domain.getIdWorkDay())
                .idFacultyPolicy(domain.getIdFacultyPolicy())
                .idProfessionalSchool(domain.getIdProfessionalSchool())
                .idWeekDay(domain.getIdWeekDay())
                .isWorkDay(domain.getIsWorkDay())
                .build();
    }
}