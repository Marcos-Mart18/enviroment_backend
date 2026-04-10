package pe.edu.upeu.gestionambientes.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * @deprecated Esta configuración está DEPRECADA.
 * Ya no se usa -我们现在使用 UnifiedEntityManagerConfig.
 * Este archivo se mantiene para compatibilidad hacia atrás.
 */
@Configuration
@Profile("!unified-em")  // Deshabilitado cuando se usa el perfil unificado
public class MultiSchemaEntityManagerConfig {
    // Ya no hace nada - toda la configuración está en UnifiedEntityManagerConfig
}
