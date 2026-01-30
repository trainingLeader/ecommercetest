package com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories;

import com.ecommercetest.domain.country.Country;
import com.ecommercetest.domain.port.repository.CountryRepositoryPort;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.mappers.CountryPersistenceMapper;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class CountryRepositoryAdapter implements CountryRepositoryPort {

    private final CountryJpaRepository countryJpaRepository;
    private final CountryPersistenceMapper mapper;

    public CountryRepositoryAdapter(CountryJpaRepository countryJpaRepository, CountryPersistenceMapper mapper) {
        this.countryJpaRepository = countryJpaRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public Country save(Country country) {
        return mapper.toDomain(countryJpaRepository.save(mapper.toEntity(country)));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Country> findById(UUID id) {
        return countryJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Country> findByIsoCode(String isoCode) {
        return countryJpaRepository.findByIsoCode(normalizeIsoCode(isoCode)).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Country> findAll() {
        return countryJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        countryJpaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByIsoCode(String isoCode) {
        return countryJpaRepository.existsByIsoCode(normalizeIsoCode(isoCode));
    }

    private String normalizeIsoCode(String isoCode) {
        if (isoCode == null || isoCode.isBlank()) {
            throw new IllegalArgumentException("isoCode is required");
        }
        return isoCode.trim().toUpperCase(Locale.ROOT);
    }
}
