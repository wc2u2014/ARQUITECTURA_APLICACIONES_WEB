package com.bank.bankproductsapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad JPA que representa una transacción financiera en el sistema.
 * Esta clase mapea la tabla 'transacciones' en la base de datos
 * y registra todas las operaciones realizadas por los clientes.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Data
@Entity
@Table(name = "transacciones")
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El tipo de transacción es obligatorio")
    @Size(max = 50, message = "El tipo de transacción no puede exceder 50 caracteres")
    @Column(name = "tipo_transaccion", nullable = false, length = 50)
    private String tipoTransaccion;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor a 0")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal monto;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(length = 500)
    private String descripcion;

    @Column(name = "fecha_transaccion", nullable = false)
    private LocalDateTime fechaTransaccion = LocalDateTime.now();

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 20, message = "El estado no puede exceder 20 caracteres")
    @Column(nullable = false, length = 20)
    private String estado = "PENDIENTE";

    // Relación muchos a uno con cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // Relación muchos a uno con producto bancario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private ProductoBancario producto;

    // Campos opcionales para diferentes tipos de transacción
    @Column(name = "numero_referencia", length = 50)
    private String numeroReferencia;

    @Column(name = "canal_transaccion", length = 50)
    private String canalTransaccion;

    @Column(name = "ip_origen", length = 45)
    private String ipOrigen;

    /**
     * Verifica si la transacción está completada
     * @return true si el estado es COMPLETADA
     */
    public boolean estaCompletada() {
        return "COMPLETADA".equalsIgnoreCase(estado);
    }

    /**
     * Verifica si la transacción está pendiente
     * @return true si el estado es PENDIENTE
     */
    public boolean estaPendiente() {
        return "PENDIENTE".equalsIgnoreCase(estado);
    }

    /**
     * Marca la transacción como completada
     */
    public void completar() {
        this.estado = "COMPLETADA";
        this.fechaTransaccion = LocalDateTime.now();
    }

    /**
     * Marca la transacción como fallida
     */
    public void fallar() {
        this.estado = "FALLIDA";
    }

    /**
     * Calcula el valor total con intereses si aplica
     * @return monto total incluyendo intereses
     */
    public BigDecimal calcularMontoTotal() {
        if (producto != null && "DEPOSITO".equalsIgnoreCase(tipoTransaccion)) {
            BigDecimal interes = producto.calcularInteresMensual();
            return monto.add(interes);
        }
        return monto;
    }
}
