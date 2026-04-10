package pe.edu.upeu.gestionambientes.modules.auth.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_role")
    private Long idRole;

    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    // Removed ManyToMany users - nueva schema no usa esta relación

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Role role)) return false;
        return idRole != null && idRole.equals(role.idRole);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
