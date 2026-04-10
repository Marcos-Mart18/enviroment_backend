package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class Plan {
    private Long idPlan;
    private String name;

    public Plan() {
    }

    public Plan(Long idPlan, String name) {
        this.idPlan = idPlan;
        this.name = name;
    }

    public Long getIdPlan() { return idPlan; }
    public void setIdPlan(Long idPlan) { this.idPlan = idPlan; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}