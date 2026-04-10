-- ============================================================
-- Índices para el módulo INCIDENT
-- ============================================================

CREATE INDEX IF NOT EXISTS idx_incident_severity
    ON incident.incident (id_severity);

CREATE INDEX IF NOT EXISTS idx_incident_status
    ON incident.incident (id_status);

CREATE INDEX IF NOT EXISTS idx_incident_academic_space
    ON incident.incident (id_academic_space);

CREATE INDEX IF NOT EXISTS idx_incident_active
    ON incident.incident (id_incident)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_incident_attachment_incident
    ON incident.incident_attachment (id_incident);
