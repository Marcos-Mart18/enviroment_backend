package pe.edu.upeu.gestionambientes.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import pe.edu.upeu.gestionambientes.modules.auth.config.AuthModuleConfig;
import pe.edu.upeu.gestionambientes.config.modules.CourseModuleConfig;
import pe.edu.upeu.gestionambientes.config.modules.EnvironmentModuleConfig;
import pe.edu.upeu.gestionambientes.config.modules.IncidentModuleConfig;
import pe.edu.upeu.gestionambientes.config.modules.InventoryModuleConfig;
import pe.edu.upeu.gestionambientes.config.modules.ScheduleModuleConfig;
import pe.edu.upeu.gestionambientes.config.modules.UserModuleConfig;

@Configuration
@Import({
        GestionAmbientesDataSourceConfig.class,
        AuthModuleConfig.class,
        UserModuleConfig.class,
        CourseModuleConfig.class,
        ScheduleModuleConfig.class,
        InventoryModuleConfig.class,
        IncidentModuleConfig.class,
        EnvironmentModuleConfig.class
})
public class GestionAmbientesModuleConfig {
    // TODO: add bean definitions for shared security filters and cross-module adapters.
}
