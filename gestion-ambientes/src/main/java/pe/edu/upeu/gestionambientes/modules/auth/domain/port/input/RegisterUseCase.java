package pe.edu.upeu.gestionambientes.modules.auth.domain.port.input;

import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;

public interface RegisterUseCase {
    
    AuthUser register(String username, String password, Long userProfileId);
}
