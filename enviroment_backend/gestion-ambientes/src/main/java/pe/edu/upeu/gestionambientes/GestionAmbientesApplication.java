package pe.edu.upeu.gestionambientes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;
import org.springframework.context.annotation.Import;
import pe.edu.upeu.gestionambientes.config.GestionAmbientesModuleConfig;

@ComponentScan(
        basePackages = {
        "pe.edu.upeu.gestionambientes",
        "pe.edu.upeu.gestionambientes.test",  // Para MinimalTestController
        "pe.edu.upeu.gestionambientes.modules.auth",
        "pe.edu.upeu.gestionambientes.modules.user",
        "pe.edu.upeu.gestionambientes.modules.course",
        "pe.edu.upeu.gestionambientes.modules.schedule",
        "pe.edu.upeu.gestionambientes.modules.environment",
        "pe.edu.upeu.gestionambientes.modules.inventory",
        "pe.edu.upeu.gestionambientes.modules.incident"
        },
        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
@SpringBootApplication
@Import(GestionAmbientesModuleConfig.class)
public class GestionAmbientesApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(GestionAmbientesApplication.class);
        // The monolith profile remains opt-in until reviewers green-light running it.
        app.setAdditionalProfiles("monolith-static");
        app.run(args);
    }
}
