CREATE TABLE country (
    id UUID NOT NULL,
    name VARCHAR(120) NOT NULL,
    iso_code VARCHAR(10) NOT NULL,
    CONSTRAINT pk_country PRIMARY KEY (id),
    CONSTRAINT uk_country_iso_code UNIQUE (iso_code)
);
