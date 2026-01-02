package com.biblioteca.biblioteca_api.infra.springdoc;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringDocConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("bearer-key",
                            new SecurityScheme()
                                    .type(SecurityScheme.Type.HTTP)
                                    .scheme("bearer")
                                    .bearerFormat("JWT")))
                .info(new Info()
                        .title("Biblioteca API")
                        .description("API Rest da Biblioteca, contendo as funcionalidades de CRUD de livros e criação de usuarios, separados por admin e user")
                        .contact(new Contact()
                                .name("Dhomini Silva")
                                .email("dhominisilva1@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://biblioteca.com/licenca")));
    }

}
