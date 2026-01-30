package com.ecommercetest.domain.port.repository;

import com.ecommercetest.domain.country.model.Country;
import com.ecommercetest.domain.country.model.CountryId;

import java.util.List;
import java.util.Optional;

public interface CountryRepository {
    Country save(Country country);

    Optional<Country> findById(CountryId id);

    Optional<Country> findByIsoCode2(String isoCode2);

    Optional<Country> findByIsoCode3(String isoCode3);

    List<Country> findAll();

    void deleteById(CountryId id);
}
