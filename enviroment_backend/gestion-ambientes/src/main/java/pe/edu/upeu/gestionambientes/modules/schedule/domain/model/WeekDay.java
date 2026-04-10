package pe.edu.upeu.gestionambientes.modules.schedule.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeekDay {
    private Long idWeekDay;
    private String name;
    private Boolean isActive;
}
