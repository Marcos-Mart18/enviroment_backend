package pe.edu.upeu.gestionambientes.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuración UNIFICADA de Entity Manager para el monolito.
 * Un solo EntityManagerFactory y TransactionManager para todas las entidades.
 * 
 * La BD tiene todas las tablas en el schema 'public' (unificado según bd.sql).
 */
@Configuration
@EnableTransactionManagement
public class UnifiedEntityManagerConfig {

    @Autowired
    private DataSource dataSource;
    
    @Value("${spring.jpa.hibernate.ddl-auto:validate}")
    private String ddlAuto;

    /**
     * EntityManagerFactory ÚNICO para toda la aplicación.
     * Escanea todos los paquetes de entidades.
     */
    @Primary
    @Bean(name = "entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(dataSource)
                .packages(
                        // Todos los paquetes de entidades - unificadas en public schema
                        "pe.edu.upeu.gestionambientes.modules.auth",
                        "pe.edu.upeu.gestionambientes.modules.user",
                        "pe.edu.upeu.gestionambientes.modules.course",
                        "pe.edu.upeu.gestionambientes.modules.schedule",
                        "pe.edu.upeu.gestionambientes.modules.environment",
                        "pe.edu.upeu.gestionambientes.modules.inventory",
                        "pe.edu.upeu.gestionambientes.modules.incident"
                )
                .persistenceUnit("monolithPU")
                .properties(jpaProperties())
                .build();
    }

    /**
     * TransactionManager ÚNICO para toda la aplicación.
     */
    @Primary
    @Bean(name = "transactionManager")
    public PlatformTransactionManager transactionManager(
            @Qualifier("entityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    /**
     * Propiedades JPA unificadas - todas las tablas en schema 'public'.
     */
    private Map<String, Object> jpaProperties() {
        Map<String, Object> props = new HashMap<>();
        // none = no valida el schema, usa las tablas existentes
        props.put("hibernate.hbm2ddl.auto", "none");
        props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        props.put("hibernate.show_sql", false);
        props.put("hibernate.default_schema", "public");
        return props;
    }
}
