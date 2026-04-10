package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "faculty_work_days")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyWorkDayEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_work_day")
    private Long idWorkDay;
    
    @Column(name = "id_faculty_policy")
    private Long idFacultyPolicy;
    
    @Column(name = "id_professional_school")
    private Integer idProfessionalSchool;
    
    @Column(name = "id_week_day", nullable = false)
    private Long idWeekDay;
    
    @Column(name = "is_work_day", nullable = false)
    private Boolean isWorkDay;
}