package com.bank.bankproductsapi.exceptions;

/**
 * Excepción lanzada cuando un producto bancario no es encontrado.
 * Se utiliza para casos donde se busca un producto por ID que no existe.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
public class ProductoBancarioNotFoundException extends RuntimeException {

    public ProductoBancarioNotFoundException(String message) {
        super(message);
    }

    public ProductoBancarioNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ProductoBancarioNotFoundException(Long id) {
        super("Producto bancario no encontrado con ID: " + id);
    }
}
