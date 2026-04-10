package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class CourseAssignmentCourse {
    private Long idCourseAssignmentCourse;
    private Long idCourse;
    private Course course;
    private Long idCourseAssignment;
    private CourseAssignment courseAssignment;
    private Long idGroup;
    private Group group;

    public CourseAssignmentCourse() {
    }

    public CourseAssignmentCourse(Long idCourseAssignmentCourse, Long idCourse, Long idCourseAssignment, Long idGroup) {
        this.idCourseAssignmentCourse = idCourseAssignmentCourse;
        this.idCourse = idCourse;
        this.idCourseAssignment = idCourseAssignment;
        this.idGroup = idGroup;
    }

    public Long getIdCourseAssignmentCourse() { return idCourseAssignmentCourse; }
    public void setIdCourseAssignmentCourse(Long idCourseAssignmentCourse) { this.idCourseAssignmentCourse = idCourseAssignmentCourse; }
    public Long getIdCourse() { return idCourse; }
    public void setIdCourse(Long idCourse) { this.idCourse = idCourse; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public Long getIdCourseAssignment() { return idCourseAssignment; }
    public void setIdCourseAssignment(Long idCourseAssignment) { this.idCourseAssignment = idCourseAssignment; }
    public CourseAssignment getCourseAssignment() { return courseAssignment; }
    public void setCourseAssignment(CourseAssignment courseAssignment) { this.courseAssignment = courseAssignment; }
    public Long getIdGroup() { return idGroup; }
    public void setIdGroup(Long idGroup) { this.idGroup = idGroup; }
    public Group getGroup() { return group; }
    public void setGroup(Group group) { this.group = group; }
}