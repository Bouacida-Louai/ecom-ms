package org.sid.customerservice.config;

import org.springframework.stereotype.Component;
import org.sid.customerservice.entities.Customer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;


@Component
public class Config {
    @Bean
    public RepositoryRestConfigurer repositoryRestConfigurer() {
        return RepositoryRestConfigurer.withConfig(config -> {
            config.exposeIdsFor(Customer.class);
            config.setDefaultMediaType(org.springframework.http.MediaType.APPLICATION_JSON);
            config.useHalAsDefaultJsonMediaType(false); // 👈 forces plain JSON, no HAL
        });
    }
}
