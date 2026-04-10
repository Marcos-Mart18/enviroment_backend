package pe.edu.upeu.gestionambientes.modules.auth.domain.port.input;

import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;

import java.util.List;

public interface UserManagementUseCase {
    
    AuthUser getUserById(Long id);
    
    AuthUser getUserByProfileId(Long profileId);
    
    List<AuthUser> getAllUsers();
    
    AuthUser updateUser(Long id, AuthUser user);

    AuthUser updateUserActiveStatusByProfileId(Long profileId, Boolean isActive);
    
    void deleteUser(Long id);
    
    void assignRoleToUser(Long userId, String roleName);
    
    void removeRoleFromUser(Long userId, String roleName);
}
