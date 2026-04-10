package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeekDayResponse {
    private Long idWeekDay;
    private String name;
    private Boolean isActive;
}
