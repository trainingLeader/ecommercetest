package com.ecommercetest.domain.port.repository;

import com.ecommercetest.domain.country.Country;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CountryRepositoryPort {
    Country save(Country country);

    Optional<Country> findById(UUID id);

    Optional<Country> findByIsoCode(String isoCode);

    List<Country> findAll();

    void deleteById(UUID id);

    boolean existsByIsoCode(String isoCode);
}
