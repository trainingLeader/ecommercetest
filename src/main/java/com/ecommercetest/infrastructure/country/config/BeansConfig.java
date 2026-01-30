package com.ecommercetest.infrastructure.country.config;

import com.ecommercetest.domain.port.repository.CountryRepository;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.mappers.CountryPersistenceMapper;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories.CountryJpaRepository;
import com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories.CountryRepositoryAdapter;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.ecommercetest.infrastructure.country.adapters.out.persistence.repositories")
@EntityScan(basePackages = "com.ecommercetest.infrastructure.country.adapters.out.persistence.entity")
public class BeansConfig {

    @Bean
    public CountryPersistenceMapper countryPersistenceMapper() {
        return new CountryPersistenceMapper();
    }

    @Bean
    public CountryRepository countryRepository(
            CountryJpaRepository jpaRepository,
            CountryPersistenceMapper mapper
    ) {
        return new CountryRepositoryAdapter(jpaRepository, mapper);
    }
}
