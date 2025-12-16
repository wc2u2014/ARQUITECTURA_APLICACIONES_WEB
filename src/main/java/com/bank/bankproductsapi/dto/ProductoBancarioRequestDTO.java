package com.bank.bankproductsapi.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

/**
 * DTO (Data Transfer Object) para las solicitudes de creación y actualización
 * de productos bancarios. Contiene todas las validaciones de entrada
 * y representa los datos que el cliente envía a la API.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Data
public class ProductoBancarioRequestDTO {

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 100, message = "El nombre del producto no puede exceder 100 caracteres")
    private String nombreProducto;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    @NotNull(message = "La tasa de interés es obligatoria")
    @DecimalMin(value = "0.0", inclusive = false, message = "La tasa de interés debe ser mayor a 0")
    @DecimalMax(value = "100.0", message = "La tasa de interés no puede exceder 100%")
    private BigDecimal tasaInteres;

    @NotBlank(message = "El tipo de producto es obligatorio")
    @Size(max = 50, message = "El tipo de producto no puede exceder 50 caracteres")
    private String tipoProducto;

    @NotNull(message = "El monto mínimo es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto mínimo debe ser mayor a 0")
    private BigDecimal montoMinimo;

    @NotNull(message = "El monto máximo es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto máximo debe ser mayor a 0")
    private BigDecimal montoMaximo;

}
