package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.WeekDay;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.WeekDayRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.WeekDayResponse;

@Component
public class WeekDayDtoMapper {
    
    public WeekDay toDomain(WeekDayRequest request) {
        return WeekDay.builder()
                .name(request.getName())
                .isActive(request.getIsActive())
                .build();
    }
    
    public WeekDayResponse toResponse(WeekDay domain) {
        return WeekDayResponse.builder()
                .idWeekDay(domain.getIdWeekDay())
                .name(domain.getName())
                .isActive(domain.getIsActive())
                .build();
    }
}
