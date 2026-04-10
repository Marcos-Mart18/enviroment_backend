package pe.edu.upeu.gestionambientes.modules.schedule.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    private Long idSchedule;
    private LocalTime startTime;
    private LocalTime endTime;
    private Boolean isActive;
    private Boolean isLocked;
    private String status;
    private Long idTypeHour;
    private Long idAcademicSpace;
    private Long idWeekDay;
    private Long idCourseAssignment;
}