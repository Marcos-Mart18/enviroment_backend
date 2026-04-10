package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class Faculty {
    private Long idFaculty;
    private String name;

    public Faculty() {
    }

    public Faculty(Long idFaculty, String name) {
        this.idFaculty = idFaculty;
        this.name = name;
    }

    public Long getIdFaculty() { return idFaculty; }
    public void setIdFaculty(Long idFaculty) { this.idFaculty = idFaculty; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}