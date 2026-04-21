package com.propertymithra.propertymithra_api.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    private static final String BEARER_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI propertyMithraOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PropertyMithra API")
                        .description("Backend APIs for PropertyMithra Phase 1")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("PropertyMithra Engineering")
                                .email("mrnaidu571@gmail.com"))
                        .license(new License()
                                .name("Internal Use")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation")
                        .url("https://propertymithra.com"))
                .addSecurityItem(new SecurityRequirement().addList(BEARER_SCHEME_NAME))
                .schemaRequirement(BEARER_SCHEME_NAME,
                        new SecurityScheme()
                                .name(BEARER_SCHEME_NAME)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT"));
    }
}
