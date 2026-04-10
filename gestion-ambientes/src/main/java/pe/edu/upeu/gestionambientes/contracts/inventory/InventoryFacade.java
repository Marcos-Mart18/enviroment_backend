package pe.edu.upeu.gestionambientes.contracts.inventory;

import pe.edu.upeu.gestionambientes.contracts.dto.InventoryAsset;

import java.util.List;
import java.util.Optional;

/**
 * Inventory abstractions shared with the incident, environment and course
 * modules once they co-exist inside the monolith runtime.
 */
public interface InventoryFacade {

    Optional<InventoryAsset> findByTag(String tag);

    List<InventoryAsset> listAssetsByType(String type);
}
