package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cycle")
public class CycleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cycle")
    private Long idCycle;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_professional_school", nullable = false)
    private ProfessionalSchoolEntity professionalSchool;

    public Long getIdCycle() {
        return idCycle;
    }

    public void setIdCycle(Long idCycle) {
        this.idCycle = idCycle;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProfessionalSchoolEntity getProfessionalSchool() {
        return professionalSchool;
    }

    public void setProfessionalSchool(ProfessionalSchoolEntity professionalSchool) {
        this.professionalSchool = professionalSchool;
    }
}