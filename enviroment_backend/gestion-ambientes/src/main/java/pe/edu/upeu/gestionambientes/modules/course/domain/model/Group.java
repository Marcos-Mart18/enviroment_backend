package pe.edu.upeu.gestionambientes.modules.course.domain.model;

public class Group {

    private Long idGroup;
    private String groupNumber;
    private Integer capacity;
    // idCycle and cycle removed - no cycle table in new schema

    public Group() {
    }

    public Group(Long idGroup, String groupNumber, Integer capacity) {
        this.idGroup = idGroup;
        this.groupNumber = groupNumber;
        this.capacity = capacity;
    }

    public Long getIdGroup() { return idGroup; }
    public void setIdGroup(Long idGroup) { this.idGroup = idGroup; }
    public String getGroupNumber() { return groupNumber; }
    public void setGroupNumber(String groupNumber) { this.groupNumber = groupNumber; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public boolean hasCapacity() {
        return capacity != null && capacity > 0;
    }
}
