package com.ecommercetest.domain.country.model;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public final class CountryId implements Serializable {
    private static final long serialVersionUID = 1L;

    private final UUID value;

    private CountryId(UUID value) {
        this.value = Objects.requireNonNull(value, "value");
    }

    public static CountryId of(UUID value) {
        return new CountryId(value);
    }

    public static CountryId newId() {
        return new CountryId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CountryId countryId = (CountryId) o;
        return value.equals(countryId.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
