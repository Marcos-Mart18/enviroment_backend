package pe.edu.upeu.gestionambientes.modules.schedule.domain.model;

import lombok.*;

/**
 * Lightweight representation of an academic space for scheduling purposes.
 * Carries only the information needed by the schedule optimizer.
 */
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AcademicSpace {
    private Long idAcademicSpace;
    private Integer capacity;
    private Long idBuilding;
    private Long idFloor;
}
