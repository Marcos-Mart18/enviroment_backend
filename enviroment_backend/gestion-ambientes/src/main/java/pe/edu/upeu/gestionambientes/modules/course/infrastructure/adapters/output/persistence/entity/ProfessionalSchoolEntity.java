package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "professional_school")
public class ProfessionalSchoolEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_professional_school")
    private Long idProfessionalSchool;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_faculty", nullable = false)
    private FacultyEntity faculty;

    public Long getIdProfessionalSchool() {
        return idProfessionalSchool;
    }

    public void setIdProfessionalSchool(Long idProfessionalSchool) {
        this.idProfessionalSchool = idProfessionalSchool;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FacultyEntity getFaculty() {
        return faculty;
    }

    public void setFaculty(FacultyEntity faculty) {
        this.faculty = faculty;
    }
}