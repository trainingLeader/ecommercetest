package com.ecommercetest.domain.country;

import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

public final class Country {
    private final UUID id;
    private final String name;
    private final String isoCode;

    public Country(UUID id, String name, String isoCode) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.name = validateName(name);
        this.isoCode = validateIsoCode(isoCode);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIsoCode() {
        return isoCode;
    }

    private static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        return name.trim();
    }

    private static String validateIsoCode(String isoCode) {
        if (isoCode == null || isoCode.isBlank()) {
            throw new IllegalArgumentException("isoCode is required");
        }
        return isoCode.trim().toUpperCase(Locale.ROOT);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Country)) {
            return false;
        }
        Country country = (Country) o;
        return id.equals(country.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Country{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", isoCode='" + isoCode + '\'' +
                '}';
    }
}
