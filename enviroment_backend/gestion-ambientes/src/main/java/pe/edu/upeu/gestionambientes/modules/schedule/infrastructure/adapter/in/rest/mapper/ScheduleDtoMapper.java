package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.Schedule;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.ScheduleRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.ScheduleResponse;

@Component
public class ScheduleDtoMapper {
    
    public Schedule toDomain(ScheduleRequest request) {
        return Schedule.builder()
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .isActive(request.getIsActive())
                .idTypeHour(request.getIdTypeHour())
                .idAcademicSpace(request.getIdAcademicSpace())
                .idWeekDay(request.getIdWeekDay())
                .build();
    }
    
    public ScheduleResponse toResponse(Schedule domain) {
        return ScheduleResponse.builder()
                .idSchedule(domain.getIdSchedule())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .isActive(domain.getIsActive())
                .idTypeHour(domain.getIdTypeHour())
                .idAcademicSpace(domain.getIdAcademicSpace())
                .idWeekDay(domain.getIdWeekDay())
                .build();
    }
}