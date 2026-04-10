package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class Teacher {

    private Long idTeacher;
    private String name;
    private String lastName;
    private String email;
    private Boolean isActive;

    public Teacher() {
    }

    public Teacher(Long idTeacher, String name, String lastName, String email) {
        this.idTeacher = idTeacher;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
    }

    public Long getIdTeacher() {
        return idTeacher;
    }

    public void setIdTeacher(Long idTeacher) {
        this.idTeacher = idTeacher;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return name + " " + lastName;
    }

    public void setFullName(String fullName) {
        // Legacy setter - split if needed
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
