CREATE TABLE IF NOT EXISTS countries (
    id UUID PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    iso_code2 CHAR(2) NOT NULL,
    iso_code3 CHAR(3) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX IF NOT EXISTS ux_countries_iso_code2 ON countries (iso_code2);
CREATE UNIQUE INDEX IF NOT EXISTS ux_countries_iso_code3 ON countries (iso_code3);
