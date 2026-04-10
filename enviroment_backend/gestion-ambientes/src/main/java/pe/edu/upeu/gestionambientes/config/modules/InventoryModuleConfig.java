package pe.edu.upeu.gestionambientes.config.modules;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Inventory module configuration.
 * Enables component scanning for gestionambientes inventory module beans.
 */
@Configuration
@ComponentScan(
        basePackages = "pe.edu.upeu.gestionambientes.modules.inventory",
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
@EnableJpaRepositories(
        basePackages = "pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.persistence.repository")
public class InventoryModuleConfig {
}
