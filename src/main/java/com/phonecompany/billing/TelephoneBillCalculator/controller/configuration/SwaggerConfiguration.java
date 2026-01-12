package com.phonecompany.billing.TelephoneBillCalculator.controller.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI openApi(@Value("${springdoc.openapi.version}") String apiVersion) {

        return new OpenAPI()
                .info(new Info()
                        .title("Emails: Posting Service")
                        .version(apiVersion)
                        .description("Documentation of the Emails Posting Service API"));
    }

}
