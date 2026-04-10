package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.TeacherAvailability;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.TeacherAvailabilityRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.TeacherAvailabilityResponse;

@Component
public class TeacherAvailabilityDtoMapper {
    
    public TeacherAvailability toDomain(TeacherAvailabilityRequest request) {
        return TeacherAvailability.builder()
                .idTeacher(request.getIdTeacher())
                .idWeekDay(request.getIdWeekDay())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .isAvailable(request.getIsAvailable())
                .build();
    }
    
    public TeacherAvailabilityResponse toResponse(TeacherAvailability domain) {
        return TeacherAvailabilityResponse.builder()
                .idAvailability(domain.getIdAvailability())
                .idTeacher(domain.getIdTeacher())
                .idWeekDay(domain.getIdWeekDay())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .isAvailable(domain.getIsAvailable())
                .build();
    }
}