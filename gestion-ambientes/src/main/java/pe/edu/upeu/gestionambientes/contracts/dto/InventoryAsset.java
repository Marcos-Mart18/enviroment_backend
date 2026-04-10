package pe.edu.upeu.gestionambientes.contracts.dto;

/**
 * Represents a minimal subset of inventory attributes shared between modules.
 */
public record InventoryAsset(
        Long id,
        String tag,
        String assetType,
        String status
) {
}
