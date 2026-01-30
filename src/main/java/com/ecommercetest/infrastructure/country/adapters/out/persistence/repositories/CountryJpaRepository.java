package com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories;

import com.ecommercetest.infrastructure.country.adapters.out.persistence.entity.CountryEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryJpaRepository extends JpaRepository<CountryEntity, UUID> {
    Optional<CountryEntity> findByIsoCode2(String isoCode2);

    Optional<CountryEntity> findByIsoCode3(String isoCode3);
}
