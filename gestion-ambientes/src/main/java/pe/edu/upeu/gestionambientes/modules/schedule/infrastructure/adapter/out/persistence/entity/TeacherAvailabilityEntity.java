package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Entity
@Table(name = "teacher_availability")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherAvailabilityEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_availability")
    private Long idAvailability;
    
    @Column(name = "id_teacher", nullable = false)
    private Long idTeacher;
    
    @Column(name = "id_week_day", nullable = false)
    private Long idWeekDay;
    
    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;
    
    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;
    
    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable;
}