package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_course")
    private Long idCourse;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "code", unique = true, length = 20, nullable = false)
    private String code;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "credits", nullable = false)
    private Integer credits = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "modality", length = 20)
    private CourseModality modality = CourseModality.PRESENCIAL;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "theoretical_hours", nullable = false)
    private Integer theoreticalHours = 0;

    @Column(name = "practical_hours", nullable = false)
    private Integer practicalHours = 0;

    @Column(name = "total_hours")
    private Integer totalHours;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_course_type", nullable = false)
    private CourseTypeEntity courseType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_plan", nullable = false)
    private PlanEntity plan;

    @Column(name = "is_active")
    private Boolean isActive = true;

    public enum CourseModality {
        PRESENCIAL, VIRTUAL, SEMIPRESENCIAL, HÍBRIDO
    }

    public Long getIdCourse() {
        return idCourse;
    }

    public void setIdCourse(Long idCourse) {
        this.idCourse = idCourse;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public CourseModality getModality() {
        return modality;
    }

    public void setModality(CourseModality modality) {
        this.modality = modality;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getTheoreticalHours() {
        return theoreticalHours;
    }

    public void setTheoreticalHours(Integer theoreticalHours) {
        this.theoreticalHours = theoreticalHours;
    }

    public Integer getPracticalHours() {
        return practicalHours;
    }

    public void setPracticalHours(Integer practicalHours) {
        this.practicalHours = practicalHours;
    }

    public Integer getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(Integer totalHours) {
        this.totalHours = totalHours;
    }

    public CourseTypeEntity getCourseType() {
        return courseType;
    }

    public void setCourseType(CourseTypeEntity courseType) {
        this.courseType = courseType;
    }

    public PlanEntity getPlan() {
        return plan;
    }

    public void setPlan(PlanEntity plan) {
        this.plan = plan;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}