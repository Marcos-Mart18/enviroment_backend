package pe.edu.upeu.gestionambientes.modules.auth.domain.port.input;

import pe.edu.upeu.gestionambientes.modules.auth.domain.model.AuthUser;

import java.util.Map;

public interface LoginUseCase {
    
    Map<String, Object> login(String username, String password);
    
    AuthUser getUserByUsername(String username);
}
