package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course_type")
public class CourseTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_course_type")
    private Long idCourseType;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    public Long getIdCourseType() {
        return idCourseType;
    }

    public void setIdCourseType(Long idCourseType) {
        this.idCourseType = idCourseType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}