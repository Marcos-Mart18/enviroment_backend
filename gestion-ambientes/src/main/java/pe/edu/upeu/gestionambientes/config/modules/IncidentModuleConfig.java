package pe.edu.upeu.gestionambientes.config.modules;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Incident module configuration.
 * Enables component scanning for gestionambientes incident module beans.
 */
@Configuration
@ComponentScan(
        basePackages = "pe.edu.upeu.gestionambientes.modules.incident",
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
@EnableJpaRepositories(
        basePackages = "pe.edu.upeu.gestionambientes.modules.incident.infrastructure.repository.jpa")
public class IncidentModuleConfig {
}
