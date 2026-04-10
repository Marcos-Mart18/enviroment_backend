package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.input.rest.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GroupResponse {

    private Long idGroup;
    private String groupNumber;
    private Integer capacity;
    private Long idCycle;

    @JsonProperty("idGrupo")
    public Long getIdGroup() { return idGroup; }

    @JsonProperty("idGrupo")
    public void setIdGroup(Long idGroup) { this.idGroup = idGroup; }

    @JsonProperty("numeroGrupo")
    public String getGroupNumber() { return groupNumber; }

    @JsonProperty("numeroGrupo")
    public void setGroupNumber(String groupNumber) { this.groupNumber = groupNumber; }

    @JsonProperty("capacidad")
    public Integer getCapacity() { return capacity; }

    @JsonProperty("capacidad")
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    @JsonProperty("idCiclo")
    public Long getIdCycle() { return idCycle; }

    @JsonProperty("idCiclo")
    public void setIdCycle(Long idCycle) { this.idCycle = idCycle; }
}