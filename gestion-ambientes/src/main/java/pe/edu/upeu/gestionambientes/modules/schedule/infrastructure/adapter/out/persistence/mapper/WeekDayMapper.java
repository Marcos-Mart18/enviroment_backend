package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.WeekDay;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity.WeekDayEntity;

@Component
public class WeekDayMapper {
    
    public WeekDay toDomain(WeekDayEntity entity) {
        if (entity == null) {
            return null;
        }
        return WeekDay.builder()
                .idWeekDay(entity.getIdWeekDay())
                .name(entity.getName())
                .isActive(entity.getIsActive())
                .build();
    }
    
    public WeekDayEntity toEntity(WeekDay domain) {
        if (domain == null) {
            return null;
        }
        return WeekDayEntity.builder()
                .idWeekDay(domain.getIdWeekDay())
                .name(domain.getName())
                .isActive(domain.getIsActive())
                .build();
    }
}
