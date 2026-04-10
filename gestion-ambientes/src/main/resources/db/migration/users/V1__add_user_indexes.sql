-- ============================================================
-- Índices adicionales para USERS/AUTH
-- ============================================================

CREATE INDEX IF NOT EXISTS idx_users_user_profile_active
    ON users.user_profile (id_user_profile)
    WHERE is_active = true;

CREATE INDEX IF NOT EXISTS idx_auth_user_active
    ON auth.auth_user (id_auth_user)
    WHERE is_active = true;
