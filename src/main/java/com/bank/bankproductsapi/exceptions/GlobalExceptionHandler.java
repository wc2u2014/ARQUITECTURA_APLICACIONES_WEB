package com.bank.bankproductsapi.exceptions;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para la aplicación BankProductsAPI.
 * Centraliza el manejo de errores y excepciones, convirtiéndolos en respuestas HTTP
 * apropiadas con mensajes de error estructurados. Maneja validaciones, argumentos
 * inválidos, errores de base de datos y errores generales del sistema.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * Estructura de respuesta de error estándar
     */
    private static class ErrorResponse {
        private final String timestamp;
        private final int status;
        private final String error;
        private final String message;
        private final String path;

        public ErrorResponse(HttpStatus status, String error, String message, String path) {
            this.timestamp = LocalDateTime.now().toString();
            this.status = status.value();
            this.error = error;
            this.message = message;
            this.path = path;
        }

        public String getTimestamp() { return timestamp; }
        public int getStatus() { return status; }
        public String getError() { return error; }
        public String getMessage() { return message; }
        public String getPath() { return path; }
    }

    @ExceptionHandler(ProductoBancarioNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductoBancarioNotFoundException(
            ProductoBancarioNotFoundException ex) {

        log.warn("Producto bancario no encontrado: {}", ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.NOT_FOUND,
            "Producto No Encontrado",
            ex.getMessage(),
            "ProductoBancario"
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {

        log.warn("Error de validación de negocio: {}", ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.BAD_REQUEST,
            "Error de Validación",
            ex.getMessage(),
            "Validation"
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseException(DatabaseException ex) {

        log.error("Error de base de datos: {}", ex.getMessage(), ex);

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Error de Base de Datos",
            "Ha ocurrido un error interno en la base de datos. Por favor, inténtelo más tarde.",
            "Database"
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(
            DataIntegrityViolationException ex) {

        log.error("Violación de integridad de datos: {}", ex.getMessage());

        String message = "Los datos proporcionados violan las restricciones de integridad de la base de datos.";

        // Detectar tipo específico de violación
        if (ex.getMessage().contains("Duplicate entry")) {
            message = "Ya existe un registro con estos datos únicos.";
        } else if (ex.getMessage().contains("foreign key constraint")) {
            message = "No se puede realizar la operación debido a restricciones de clave foránea.";
        }

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.CONFLICT,
            "Conflicto de Datos",
            message,
            "DataIntegrity"
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ErrorResponse> handleOptimisticLockingFailureException(
            OptimisticLockingFailureException ex) {

        log.warn("Conflicto de concurrencia: {}", ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.CONFLICT,
            "Conflicto de Concurrencia",
            "El registro ha sido modificado por otro usuario. Por favor, recargue los datos e inténtelo nuevamente.",
            "Concurrency"
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFoundException(EntityNotFoundException ex) {

        log.warn("Entidad no encontrada: {}", ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.NOT_FOUND,
            "Entidad No Encontrada",
            ex.getMessage(),
            "Entity"
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException ex) {

        log.warn("Tipo de argumento incorrecto: parámetro '{}' recibió valor '{}'",
                ex.getName(), ex.getValue());

        String message = String.format("El parámetro '%s' debe ser de tipo %s, pero se recibió: %s",
            ex.getName(),
            ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "desconocido",
            ex.getValue());

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.BAD_REQUEST,
            "Tipo de Parámetro Incorrecto",
            message,
            "ParameterType"
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {

        log.warn("Argumento inválido: {}", ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.BAD_REQUEST,
            "Argumento Inválido",
            ex.getMessage(),
            "Argument"
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {

        log.warn("Errores de validación en los datos de entrada");

        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", "Error de Validación");
        response.put("message", "Los datos proporcionados no cumplen con las validaciones requeridas");

        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            fieldErrors.put(error.getField(), error.getDefaultMessage())
        );

        response.put("fieldErrors", fieldErrors);
        response.put("path", "Validation");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {

        log.error("Error interno del servidor no manejado: {}", ex.getMessage(), ex);

        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Error Interno del Servidor",
            "Ha ocurrido un error interno inesperado. Nuestro equipo ha sido notificado.",
            "General"
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

}
