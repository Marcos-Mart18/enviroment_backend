package pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.output.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthSession;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface AuthSessionJpaRepository extends JpaRepository<AuthSession, Long> {
    
    Optional<AuthSession> findByToken(String token);
    
    // Cambiado de deleteByAuthUser_IdAuthUser - ahora usa columna simple
    void deleteByIdAuthUser(Long idAuthUser);
    
    void deleteByToken(String token);
    
    @Modifying
    @Query("DELETE FROM AuthSession a WHERE a.createdAt < :cutoff")
    void deleteExpiredSessions(@Param("cutoff") LocalDateTime cutoff);

    @Modifying
    @Query("UPDATE AuthSession a SET a.isActive = false, a.logoutAt = :now WHERE a.isActive = true AND a.createdAt < :cutoff")
    void deactivateExpiredSessions(@Param("now") LocalDateTime now, @Param("cutoff") LocalDateTime cutoff);
}
