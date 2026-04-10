package pe.edu.upeu.gestionambientes.modules.inventory.domain.port.output;

import pe.edu.upeu.gestionambientes.modules.inventory.infrastructure.adapters.output.external.feign.dto.EnvAcademicSpaceDTO;

/**
 * Puerto de salida (hexagonal) para consultar información de espacios académicos.
 * Las implementaciones concretas se decide por perfil:
 * - legacy-feign: FeignAcademicSpaceLookupAdapter (usa EnvironmentFeignClient HTTP)
 * - monolith: MonolithAcademicSpaceLookupAdapter (usa EnvironmentMonitorFacade directamente)
 */
public interface AcademicSpaceLookupPort {

    /**
     * Obtiene los detalles de un espacio académico por su ID.
     */
    EnvAcademicSpaceDTO getById(Long id);
}