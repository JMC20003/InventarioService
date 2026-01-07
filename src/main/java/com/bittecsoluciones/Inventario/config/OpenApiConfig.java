package com.bittecsoluciones.Inventario.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI inventarioOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Sistema de Inventario - BIT-Tec Soluciones")
                        .description("Servicio de inventario multi-empresa para restaurantes, bodegas, ferreterías, boticas y más.")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Soporte BIT-Tec")
                                .email("soporte@bittecsoluciones.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
}
