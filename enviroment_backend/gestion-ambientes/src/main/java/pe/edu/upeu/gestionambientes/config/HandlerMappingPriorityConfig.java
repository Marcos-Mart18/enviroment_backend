package pe.edu.upeu.gestionambientes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping;
import org.springframework.web.servlet.resource.ResourceHttpRequestHandler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuración para asegurar que los controllers tengan prioridad sobre los recursos estáticos.
 */
@Configuration
public class HandlerMappingPriorityConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerLoggingInterceptor());
    }
    
    /**
     * Este método crea un SimpleUrlHandlerMapping con orden muy bajo (menos prioridad)
     * para que no intercepte los requests de API.
     */
    @Bean
    public SimpleUrlHandlerMapping customResourceHandlerMapping() {
        SimpleUrlHandlerMapping mapping = new SimpleUrlHandlerMapping();
        mapping.setOrder(Ordered.LOWEST_PRECEDENCE);  // Muy baja prioridad
        Map<String, Object> urlMap = new HashMap<>();
        // Mapeo específico para recursos estáticos, NO para /** 
        // Esto evita que capture todos los requests
        urlMap.put("/resources/**", new ResourceHttpRequestHandler());
        urlMap.put("/webjars/**", new ResourceHttpRequestHandler());
        urlMap.put("/static/**", new ResourceHttpRequestHandler());
        mapping.setUrlMap(urlMap);
        return mapping;
    }
    
    private static class HandlerLoggingInterceptor implements HandlerInterceptor {
        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
            System.out.println(">>> REQUEST: " + request.getRequestURI() + " -> HANDLER: " + handler.getClass().getName());
            return true;
        }
    }
}
