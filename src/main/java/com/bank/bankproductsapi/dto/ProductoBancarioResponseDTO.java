package com.bank.bankproductsapi.dto;

import lombok.Data;
import java.math.BigDecimal;

/**
 * DTO (Data Transfer Object) para las respuestas de la API de productos bancarios.
 * Representa los datos que se devuelven al cliente, incluyendo el ID generado
 * y toda la información del producto bancario.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Data
public class ProductoBancarioResponseDTO {

    private Long id;
    private String nombreProducto;
    private String descripcion;
    private BigDecimal tasaInteres;
    private String tipoProducto;
    private BigDecimal montoMinimo;
    private BigDecimal montoMaximo;

}
