package com.ecommercetest.infrastructure.country.config;

import com.ecommercetest.domain.port.repository.CountryRepositoryPort;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.mappers.CountryPersistenceMapper;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories.CountryJpaRepository;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories.CountryRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public CountryPersistenceMapper countryPersistenceMapper() {
        return new CountryPersistenceMapper();
    }

    @Bean
    public CountryRepositoryPort countryRepositoryPort(
            CountryJpaRepository countryJpaRepository,
            CountryPersistenceMapper countryPersistenceMapper
    ) {
        return new CountryRepositoryAdapter(countryJpaRepository, countryPersistenceMapper);
    }
}
