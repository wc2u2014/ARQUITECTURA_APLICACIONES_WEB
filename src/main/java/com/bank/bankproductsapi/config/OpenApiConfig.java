package com.bank.bankproductsapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de OpenAPI/Swagger para la documentación de la API.
 * Personaliza la información general de la API, incluyendo título,
 * versión, descripción y datos de contacto para la documentación generada.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Bank Products API")
                        .version("1.0.0")
                        .description("API REST para la gestión de productos bancarios con arquitectura limpia")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo Bancario")
                                .email("dev@bank.com")));
    }
}
