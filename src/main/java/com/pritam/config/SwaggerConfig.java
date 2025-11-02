package com.pritam.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI bodhScriptOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BodhScript Management API")
                        .description("API documentation for managing Persons, Events, and related data.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Pritam Kumar Branwal")
                                .email("pritamkumar2865@gmail.com"))
                        .license(new License().name("Apache 2.0").url("https://springdoc.org")));
    }
}
