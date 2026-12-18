package org.example.bankaccountservice.web;

import org.example.bankaccountservice.Entites.BankAccount;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
class ReadOnlyDataRest implements RepositoryRestConfigurer {
    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        config.getExposureConfiguration().forDomainType(BankAccount.class)
                .withCollectionExposure((metadata, methods) -> methods.disable(HttpMethod.POST))
                .withItemExposure((metadata, methods) -> methods.disable(HttpMethod.POST, HttpMethod.PUT, HttpMethod.PATCH, HttpMethod.DELETE));
    }
}
