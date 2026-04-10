package pe.edu.upeu.gestionambientes.config.modules;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Course module configuration.
 * Usa el EntityManager y TransactionManager unificados.
 */
@Configuration
@ComponentScan(
        basePackages = "pe.edu.upeu.gestionambientes.modules.course",
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
@EnableJpaRepositories(
        basePackages = "pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.repository")
public class CourseModuleConfig {
}
