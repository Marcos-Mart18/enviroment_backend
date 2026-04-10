package pe.edu.upeu.gestionambientes.modules.auth.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auth_session")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_auth_session")
    private Long idAuthSession;

    @Column(name = "token", nullable = false, unique = true, length = 500)
    private String token;

    @Column(name = "expires_in", nullable = false)
    private Integer expiresIn;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "logout_at")
    private LocalDateTime logoutAt;

    @Column(name = "id_auth_user", nullable = false)
    private Long idAuthUser;

    public boolean isExpired() {
        return createdAt.plusSeconds(expiresIn != null ? expiresIn : 0).isBefore(LocalDateTime.now());
    }
}