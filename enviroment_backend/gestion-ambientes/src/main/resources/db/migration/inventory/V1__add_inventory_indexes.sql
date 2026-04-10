-- ============================================================
-- Índices para el módulo INVENTORY
-- ============================================================

CREATE INDEX IF NOT EXISTS idx_inventory_resource_type
    ON inventory.resource (id_resource_type);

CREATE INDEX IF NOT EXISTS idx_inventory_resource_state
    ON inventory.resource (id_state);

CREATE INDEX IF NOT EXISTS idx_inventory_resource_active
    ON inventory.resource (id_resource)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_inventory_resource_assignment_resource
    ON inventory.resource_assignment (id_resource);

CREATE INDEX IF NOT EXISTS idx_inventory_resource_assignment_space
    ON inventory.resource_assignment (id_academic_space);

CREATE INDEX IF NOT EXISTS idx_inventory_resource_assignment_active
    ON inventory.resource_assignment (id_resource_assignment)
    WHERE is_active = true;
