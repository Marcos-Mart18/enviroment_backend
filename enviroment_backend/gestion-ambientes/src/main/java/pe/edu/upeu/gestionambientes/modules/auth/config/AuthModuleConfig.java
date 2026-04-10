package pe.edu.upeu.gestionambientes.modules.auth.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(AuthJpaConfig.class)
public class AuthModuleConfig {
    // Centralizamos el wiring del contexto Auth aquí.
}
