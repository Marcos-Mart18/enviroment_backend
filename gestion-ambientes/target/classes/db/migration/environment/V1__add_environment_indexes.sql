-- ============================================================
-- Índices para el módulo ENVIRONMENT
-- ============================================================

CREATE INDEX IF NOT EXISTS idx_environment_floor_building
    ON environment.floor (id_building);

CREATE INDEX IF NOT EXISTS idx_environment_academic_space_floor
    ON environment.academic_space (id_floor);

CREATE INDEX IF NOT EXISTS idx_environment_academic_space_type
    ON environment.academic_space (id_type_academic_space);

CREATE INDEX IF NOT EXISTS idx_environment_academic_space_state
    ON environment.academic_space (id_state);

CREATE INDEX IF NOT EXISTS idx_environment_academic_space_active
    ON environment.academic_space (id_academic_space)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_environment_floor_active
    ON environment.floor (id_floor)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_environment_building_active
    ON environment.building (id_building)
    WHERE is_active = true;
