package com.bank.bankproductsapi.exceptions;

/**
 * Excepción lanzada cuando ocurre un error en la base de datos.
 * Se utiliza para manejar errores de conectividad, constraints,
 * transacciones fallidas, etc.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
public class DatabaseException extends RuntimeException {

    public DatabaseException(String message) {
        super(message);
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public DatabaseException(String operation, String details, Throwable cause) {
        super("Error de base de datos durante la operación '" + operation + "': " + details, cause);
    }
}
