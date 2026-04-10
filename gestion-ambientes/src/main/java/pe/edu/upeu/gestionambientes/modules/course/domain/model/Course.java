package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class Course {

    private Long idCourse;
    private String name;
    private String code;
    private String description;
    private Integer credits;
    private CourseModality modality;
    private Integer duration;
    private Integer theoreticalHours;
    private Integer practicalHours;
    private Integer totalHours;
    private Long idCourseType;
    private CourseType courseType;
    private Long idPlan;
    private Plan plan;
    private Boolean isActive;

    public enum CourseModality {
        PRESENCIAL, VIRTUAL, SEMIPRESENCIAL, HÍBRIDO
    }

    public Course() {
    }

    public Course(Long idCourse, String name, String code) {
        this.idCourse = idCourse;
        this.name = name;
        this.code = code;
    }

    public Long getIdCourse() { return idCourse; }
    public void setIdCourse(Long idCourse) { this.idCourse = idCourse; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public CourseModality getModality() { return modality; }
    public void setModality(CourseModality modality) { this.modality = modality; }
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    public Integer getTheoreticalHours() { return theoreticalHours; }
    public void setTheoreticalHours(Integer theoreticalHours) { this.theoreticalHours = theoreticalHours; }
    public Integer getPracticalHours() { return practicalHours; }
    public void setPracticalHours(Integer practicalHours) { this.practicalHours = practicalHours; }
    public Integer getTotalHours() { return totalHours; }
    public void setTotalHours(Integer totalHours) { this.totalHours = totalHours; }
    public Long getIdCourseType() { return idCourseType; }
    public void setIdCourseType(Long idCourseType) { this.idCourseType = idCourseType; }
    public CourseType getCourseType() { return courseType; }
    public void setCourseType(CourseType courseType) { this.courseType = courseType; }
    public Long getIdPlan() { return idPlan; }
    public void setIdPlan(Long idPlan) { this.idPlan = idPlan; }
    public Plan getPlan() { return plan; }
    public void setPlan(Plan plan) { this.plan = plan; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}