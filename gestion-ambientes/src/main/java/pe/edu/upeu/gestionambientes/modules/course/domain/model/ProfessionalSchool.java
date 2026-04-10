package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class ProfessionalSchool {
    private Long idProfessionalSchool;
    private String name;
    private Long idFaculty;
    private Faculty faculty;

    public ProfessionalSchool() {
    }

    public ProfessionalSchool(Long idProfessionalSchool, String name, Long idFaculty) {
        this.idProfessionalSchool = idProfessionalSchool;
        this.name = name;
        this.idFaculty = idFaculty;
    }

    public Long getIdProfessionalSchool() { return idProfessionalSchool; }
    public void setIdProfessionalSchool(Long idProfessionalSchool) { this.idProfessionalSchool = idProfessionalSchool; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getIdFaculty() { return idFaculty; }
    public void setIdFaculty(Long idFaculty) { this.idFaculty = idFaculty; }
    public Faculty getFaculty() { return faculty; }
    public void setFaculty(Faculty faculty) { this.faculty = faculty; }
}