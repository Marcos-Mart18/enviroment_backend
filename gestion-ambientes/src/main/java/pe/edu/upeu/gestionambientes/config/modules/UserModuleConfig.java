package pe.edu.upeu.gestionambientes.config.modules;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * User module configuration.
 * Enables component scanning for gestionambientes user module beans.
 */
@Configuration
@ComponentScan(
        basePackages = "pe.edu.upeu.gestionambientes.modules.user",
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
@EnableJpaRepositories(
        basePackages = "pe.edu.upeu.gestionambientes.modules.user.infrastructure.persistence.repository")
public class UserModuleConfig {
}
