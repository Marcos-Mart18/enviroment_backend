package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "groups")
public class GroupEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_group")
    private Long idGroup;

    @Column(name = "group_number", length = 10, nullable = false)
    private String groupNumber;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "id_cycle", nullable = true)
    // private CycleEntity cycle;
    // Temporary removed - no cycle table in new schema

    public Long getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(Long idGroup) {
        this.idGroup = idGroup;
    }

    public String getGroupNumber() {
        return groupNumber;
    }

    public void setGroupNumber(String groupNumber) {
        this.groupNumber = groupNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    // Temporary removed - no cycle table in new schema
    // public CycleEntity getCycle() { return cycle; }
    // public void setCycle(CycleEntity cycle) { this.cycle = cycle; }
}