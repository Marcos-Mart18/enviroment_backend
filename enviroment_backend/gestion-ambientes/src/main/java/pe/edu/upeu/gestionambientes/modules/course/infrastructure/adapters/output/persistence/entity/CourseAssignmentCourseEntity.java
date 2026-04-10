package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course_assignment_course")
public class CourseAssignmentCourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_course_assignment_course")
    private Long idCourseAssignmentCourse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_course", nullable = false)
    private CourseEntity course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_course_assignment", nullable = false)
    private CourseAssignmentEntity courseAssignment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_group", nullable = false)
    private GroupEntity group;

    public Long getIdCourseAssignmentCourse() {
        return idCourseAssignmentCourse;
    }

    public void setIdCourseAssignmentCourse(Long idCourseAssignmentCourse) {
        this.idCourseAssignmentCourse = idCourseAssignmentCourse;
    }

    public CourseEntity getCourse() {
        return course;
    }

    public void setCourse(CourseEntity course) {
        this.course = course;
    }

    public CourseAssignmentEntity getCourseAssignment() {
        return courseAssignment;
    }

    public void setCourseAssignment(CourseAssignmentEntity courseAssignment) {
        this.courseAssignment = courseAssignment;
    }

    public GroupEntity getGroup() {
        return group;
    }

    public void setGroup(GroupEntity group) {
        this.group = group;
    }
}