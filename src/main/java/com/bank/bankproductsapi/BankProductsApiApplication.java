package com.bank.bankproductsapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación BankProductsAPI.
 * Esta es la clase de entrada que inicia el contexto de Spring Boot
 * y configura la aplicación para la gestión de productos bancarios.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@SpringBootApplication
public class BankProductsApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankProductsApiApplication.class, args);
    }

}
