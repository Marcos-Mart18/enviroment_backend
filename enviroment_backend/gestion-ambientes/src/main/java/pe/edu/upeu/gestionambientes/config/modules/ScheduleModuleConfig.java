package pe.edu.upeu.gestionambientes.config.modules;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Schedule module configuration.
 * Enables component scanning for gestionambientes schedule module beans.
 */
@Configuration
@ComponentScan(
        basePackages = "pe.edu.upeu.gestionambientes.modules.schedule",
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
@EnableJpaRepositories(
        basePackages = "pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.out.persistence.repository")
public class ScheduleModuleConfig {
}
