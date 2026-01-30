package com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories;

import com.ecommercetest.infrastructure.country.adapters.out.persistence.entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CountryJpaRepository extends JpaRepository<CountryEntity, UUID> {
    Optional<CountryEntity> findByIsoCode(String isoCode);

    boolean existsByIsoCode(String isoCode);
}
