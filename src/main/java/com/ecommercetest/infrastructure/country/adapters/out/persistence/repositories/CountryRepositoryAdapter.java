package com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories;

import com.ecommercetest.domain.country.model.Country;
import com.ecommercetest.domain.country.model.CountryId;
import com.ecommercetest.domain.port.repository.CountryRepository;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.mappers.CountryPersistenceMapper;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;

public class CountryRepositoryAdapter implements CountryRepository {
    private final CountryJpaRepository jpaRepository;
    private final CountryPersistenceMapper mapper;

    public CountryRepositoryAdapter(CountryJpaRepository jpaRepository, CountryPersistenceMapper mapper) {
        this.jpaRepository = Objects.requireNonNull(jpaRepository, "jpaRepository");
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }

    @Override
    @Transactional
    public Country save(Country country) {
        Country saved = mapper.toDomain(jpaRepository.save(mapper.toEntity(country)));
        return Objects.requireNonNull(saved, "saved country");
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Country> findById(CountryId id) {
        Objects.requireNonNull(id, "id");
        return jpaRepository.findById(id.getValue()).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Country> findByIsoCode2(String isoCode2) {
        return jpaRepository.findByIsoCode2(normalizeIsoCode(isoCode2, "isoCode2"))
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Country> findByIsoCode3(String isoCode3) {
        return jpaRepository.findByIsoCode3(normalizeIsoCode(isoCode3, "isoCode3"))
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Country> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(CountryId id) {
        Objects.requireNonNull(id, "id");
        jpaRepository.deleteById(id.getValue());
    }

    private String normalizeIsoCode(String isoCode, String fieldName) {
        String normalized = Objects.requireNonNull(isoCode, fieldName)
                .trim()
                .toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return normalized;
    }
}
