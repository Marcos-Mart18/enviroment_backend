package pe.edu.upeu.gestionambientes.contracts.incident;

import pe.edu.upeu.gestionambientes.contracts.dto.IncidentTicket;

import java.util.Optional;

/**
 * Minimal interface so other bounded contexts can raise or inspect incident
 * tickets without depending on Feign clients.
 */
public interface IncidentFacade {

    IncidentTicket register(IncidentTicket ticketDraft);

    Optional<IncidentTicket> findByExternalCode(String externalCode);
}
