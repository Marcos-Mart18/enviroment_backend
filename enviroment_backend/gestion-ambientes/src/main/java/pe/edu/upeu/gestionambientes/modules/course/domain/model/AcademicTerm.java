package pe.edu.upeu.gestionambientes.modules.course.domain.model;

import java.time.LocalDate;

public class AcademicTerm {
    private Long idAcademicTerm;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive;

    public AcademicTerm() {
    }

    public AcademicTerm(Long idAcademicTerm, String name, LocalDate startDate, LocalDate endDate, Boolean isActive) {
        this.idAcademicTerm = idAcademicTerm;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isActive = isActive;
    }

    public Long getIdAcademicTerm() { return idAcademicTerm; }
    public void setIdAcademicTerm(Long idAcademicTerm) { this.idAcademicTerm = idAcademicTerm; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}