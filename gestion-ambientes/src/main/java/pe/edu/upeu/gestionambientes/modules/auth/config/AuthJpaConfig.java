package pe.edu.upeu.gestionambientes.modules.auth.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "pe.edu.upeu.gestionambientes.modules.auth.infrastructure.adapter.output.persistence"
)
public class AuthJpaConfig {
}
