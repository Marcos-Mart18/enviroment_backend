package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Entity
@Table(name = "faculty_policy")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyPolicyEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_faculty_policy")
    private Long idFacultyPolicy;
    
    @Column(name = "id_professional_school")
    private Integer idProfessionalSchool;
    
    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;
    
    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;
    
    @Column(name = "travel_margin_minutes", nullable = false)
    private Integer travelMarginMinutes;
    
    @Column(name = "max_hours_per_day", nullable = false)
    private Integer maxHoursPerDay;
    
    @Column(name = "max_consecutive_hours", nullable = false)
    private Integer maxConsecutiveHours;
    
    @Column(name = "allow_split", nullable = false)
    private Boolean allowSplit;
    
    @Column(name = "min_hours_available_margin", nullable = false)
    private Integer minHoursAvailableMargin;
    
    @Column(name = "is_active")
    private Boolean isActive;
}