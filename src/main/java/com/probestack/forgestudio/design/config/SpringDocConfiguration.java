package com.probestack.forgestudio.design.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SpringDocConfiguration {

    @Bean(name = "com.probestack.forgestudio.design.config.SpringDocConfiguration.apiInfo")
    OpenAPI apiInfo() {
        return new OpenAPI()
                .info(
                        new Info()
                                .title("Model Registry Service")
                                .description("ML model registry for versioned model artifacts, metadata, and deployment  promotion. Consumes OAuth 2.0 access tokens issued by the ForgeSphere Auth  Server (Keycloak). This spec documents ONLY the business API — the OAuth  token/authorize/introspect endpoints live in the auth server's own  specification and are not implemented here. ")
                                .contact(
                                        new Contact()
                                                .name("ForgeSphere ML Platform")
                                                .email("ml-platform@forgesphere.example.com")
                                )
                                .version("1.0.0")
                )
                .components(
                        new Components()
                                .addSecuritySchemes("oauth2AuthorizationCode", new SecurityScheme()
                                        .type(SecurityScheme.Type.OAUTH2)
                                )
                                .addSecuritySchemes("oauth2ClientCredentials", new SecurityScheme()
                                        .type(SecurityScheme.Type.OAUTH2)
                                )
                )
        ;
    }
}
