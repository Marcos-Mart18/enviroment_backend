package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.Schedule;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.ScheduleEntity;

@Component
public class ScheduleMapper {
    
    public Schedule toDomain(ScheduleEntity entity) {
        if (entity == null) {
            return null;
        }
        return Schedule.builder()
                .idSchedule(entity.getIdSchedule())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .isActive(entity.getIsActive())
                .isLocked(entity.getIsLocked())
                .status(entity.getStatus())
                .idTypeHour(entity.getIdTypeHour())
                .idAcademicSpace(entity.getIdAcademicSpace())
                .idWeekDay(entity.getIdWeekDay())
                .idCourseAssignment(entity.getIdCourseAssignment())
                .build();
    }
    
    public ScheduleEntity toEntity(Schedule domain) {
        if (domain == null) {
            return null;
        }
        return ScheduleEntity.builder()
                .idSchedule(domain.getIdSchedule())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .isActive(domain.getIsActive())
                .isLocked(domain.getIsLocked())
                .status(domain.getStatus())
                .idTypeHour(domain.getIdTypeHour())
                .idAcademicSpace(domain.getIdAcademicSpace())
                .idWeekDay(domain.getIdWeekDay())
                .idCourseAssignment(domain.getIdCourseAssignment())
                .build();
    }
}