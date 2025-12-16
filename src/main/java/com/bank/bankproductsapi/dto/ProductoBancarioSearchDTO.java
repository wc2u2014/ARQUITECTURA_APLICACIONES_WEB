package com.bank.bankproductsapi.dto;

import lombok.Data;
import java.math.BigDecimal;

/**
 * DTO para parámetros de búsqueda y filtrado de productos bancarios.
 * Permite búsquedas avanzadas por múltiples criterios.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Data
public class ProductoBancarioSearchDTO {

    private String nombreProducto;
    private String tipoProducto;
    private BigDecimal tasaInteresMin;
    private BigDecimal tasaInteresMax;
    private BigDecimal montoMinimoMin;
    private BigDecimal montoMaximoMax;

    /**
     * Verifica si al menos un criterio de búsqueda está presente
     * @return true si hay criterios de búsqueda
     */
    public boolean hasSearchCriteria() {
        return nombreProducto != null && !nombreProducto.trim().isEmpty() ||
               tipoProducto != null && !tipoProducto.trim().isEmpty() ||
               tasaInteresMin != null || tasaInteresMax != null ||
               montoMinimoMin != null || montoMaximoMax != null;
    }
}
