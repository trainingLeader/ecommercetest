package com.ecommercetest.infrastructure.country.adapters.out.persistence.mappers;

import com.ecommercetest.domain.country.Country;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.entity.CountryEntity;

public class CountryPersistenceMapper {

    public CountryEntity toEntity(Country country) {
        if (country == null) {
            return null;
        }
        return new CountryEntity(country.getId(), country.getName(), country.getIsoCode());
    }

    public Country toDomain(CountryEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Country(entity.getId(), entity.getName(), entity.getIsoCode());
    }
}
