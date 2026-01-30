package com.ecommercetest.domain.country.model;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

public final class Country {
    private static final int NAME_MAX_LENGTH = 120;
    private static final Pattern ISO2_PATTERN = Pattern.compile("^[A-Z]{2}$");
    private static final Pattern ISO3_PATTERN = Pattern.compile("^[A-Z]{3}$");

    private final CountryId id;
    private final String name;
    private final String isoCode2;
    private final String isoCode3;
    private final boolean active;
    private final OffsetDateTime createdAt;
    private final OffsetDateTime updatedAt;

    private Country(
            CountryId id,
            String name,
            String isoCode2,
            String isoCode3,
            boolean active,
            OffsetDateTime createdAt,
            OffsetDateTime updatedAt
    ) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = normalizeName(name);
        this.isoCode2 = normalizeIsoCode(isoCode2, ISO2_PATTERN, "isoCode2");
        this.isoCode3 = normalizeIsoCode(isoCode3, ISO3_PATTERN, "isoCode3");
        this.active = active;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static Country createNew(String name, String isoCode2, String isoCode3) {
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        return new Country(CountryId.newId(), name, isoCode2, isoCode3, true, now, now);
    }

    public static Country restore(
            CountryId id,
            String name,
            String isoCode2,
            String isoCode3,
            boolean active,
            OffsetDateTime createdAt,
            OffsetDateTime updatedAt
    ) {
        return new Country(id, name, isoCode2, isoCode3, active, createdAt, updatedAt);
    }

    public CountryId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIsoCode2() {
        return isoCode2;
    }

    public String getIsoCode3() {
        return isoCode3;
    }

    public boolean isActive() {
        return active;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    private static String normalizeName(String name) {
        String trimmed = Objects.requireNonNull(name, "name").trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (trimmed.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("name length must be <= " + NAME_MAX_LENGTH);
        }
        return trimmed;
    }

    private static String normalizeIsoCode(String isoCode, Pattern pattern, String fieldName) {
        String normalized = Objects.requireNonNull(isoCode, fieldName)
                .trim()
                .toUpperCase(Locale.ROOT);
        if (!pattern.matcher(normalized).matches()) {
            throw new IllegalArgumentException(fieldName + " must match " + pattern.pattern());
        }
        return normalized;
    }
}
