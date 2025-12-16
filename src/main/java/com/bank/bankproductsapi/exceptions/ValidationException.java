package com.bank.bankproductsapi.exceptions;

/**
 * Excepción lanzada cuando falla una validación de negocio específica.
 * Se utiliza para validaciones personalizadas que no cubren las anotaciones
 * de Bean Validation estándar.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
