package com.ecommercetest.infrastructure.country.adapters.out.persistence.mappers;

import com.ecommercetest.domain.country.model.Country;
import com.ecommercetest.domain.country.model.CountryId;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.entity.CountryEntity;

public class CountryPersistenceMapper {

    public CountryEntity toEntity(Country country) {
        if (country == null) {
            return null;
        }
        return new CountryEntity(
                country.getId().getValue(),
                country.getName(),
                country.getIsoCode2(),
                country.getIsoCode3(),
                country.isActive(),
                country.getCreatedAt(),
                country.getUpdatedAt()
        );
    }

    public Country toDomain(CountryEntity entity) {
        if (entity == null) {
            return null;
        }
        return Country.restore(
                CountryId.of(entity.getId()),
                entity.getName(),
                entity.getIsoCode2(),
                entity.getIsoCode3(),
                entity.isActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
