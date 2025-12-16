package com.bank.bankproductsapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad JPA que representa un producto bancario en el sistema.
 * Esta clase mapea la tabla 'productos_bancarios' en la base de datos
 * y contiene todas las propiedades y validaciones de negocio para
 * los productos financieros ofrecidos por la institución bancaria.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Data
@Entity
@Table(name = "productos_bancarios")
public class ProductoBancario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 100, message = "El nombre del producto no puede exceder 100 caracteres")
    @Column(name = "nombre_producto", nullable = false, length = 100)
    private String nombreProducto;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(nullable = false, length = 500)
    private String descripcion;

    @NotNull(message = "La tasa de interés es obligatoria")
    @DecimalMin(value = "0.0", inclusive = false, message = "La tasa de interés debe ser mayor a 0")
    @DecimalMax(value = "100.0", message = "La tasa de interés no puede exceder 100%")
    @Column(name = "tasa_interes", nullable = false, precision = 5, scale = 2)
    private BigDecimal tasaInteres;

    @NotBlank(message = "El tipo de producto es obligatorio")
    @Size(max = 50, message = "El tipo de producto no puede exceder 50 caracteres")
    @Column(name = "tipo_producto", nullable = false, length = 50)
    private String tipoProducto;

    @NotNull(message = "El monto mínimo es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto mínimo debe ser mayor a 0")
    @Column(name = "monto_minimo", nullable = false, precision = 15, scale = 2)
    private BigDecimal montoMinimo;

    @NotNull(message = "El monto máximo es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto máximo debe ser mayor a 0")
    @Column(name = "monto_maximo", nullable = false, precision = 15, scale = 2)
    private BigDecimal montoMaximo;

    // Relación muchos a muchos con clientes (bidireccional)
    @ManyToMany(mappedBy = "productosContratados", fetch = FetchType.LAZY)
    private Set<Cliente> clientes = new HashSet<>();

    // Relación uno a muchos con transacciones
    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Set<Transaccion> transacciones = new HashSet<>();

    /**
     * Calcula el interés mensual basado en la tasa de interés
     * @return interés mensual
     */
    public BigDecimal calcularInteresMensual() {
        return montoMaximo.multiply(tasaInteres).divide(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(12), 2, java.math.RoundingMode.HALF_UP);
    }

    /**
     * Verifica si el monto está dentro del rango permitido
     * @param monto el monto a verificar
     * @return true si está dentro del rango
     */
    public boolean esMontoValido(BigDecimal monto) {
        return monto.compareTo(montoMinimo) >= 0 && monto.compareTo(montoMaximo) <= 0;
    }

    /**
     * Obtiene el número de clientes que tienen este producto
     * @return número de clientes
     */
    public int getNumeroClientes() {
        return clientes.size();
    }

}
