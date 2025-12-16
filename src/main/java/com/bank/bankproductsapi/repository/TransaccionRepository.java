package com.bank.bankproductsapi.repository;

import com.bank.bankproductsapi.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio JPA para la entidad Transaccion.
 * Proporciona operaciones de acceso a datos para transacciones financieras.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {

    /**
     * Busca transacciones por cliente
     * @param clienteId ID del cliente
     * @return lista de transacciones del cliente
     */
    List<Transaccion> findByClienteId(Long clienteId);

    /**
     * Busca transacciones por producto
     * @param productoId ID del producto
     * @return lista de transacciones del producto
     */
    List<Transaccion> findByProductoId(Long productoId);

    /**
     * Busca transacciones por tipo
     * @param tipoTransaccion tipo de transacción
     * @return lista de transacciones del tipo especificado
     */
    List<Transaccion> findByTipoTransaccion(String tipoTransaccion);

    /**
     * Busca transacciones por estado
     * @param estado estado de la transacción
     * @return lista de transacciones con el estado especificado
     */
    List<Transaccion> findByEstado(String estado);

    /**
     * Busca transacciones por rango de fechas
     * @param fechaInicio fecha de inicio
     * @param fechaFin fecha de fin
     * @return lista de transacciones en el rango de fechas
     */
    List<Transaccion> findByFechaTransaccionBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    /**
     * Busca transacciones por monto en un rango
     * @param montoMin monto mínimo
     * @param montoMax monto máximo
     * @return lista de transacciones en el rango de montos
     */
    List<Transaccion> findByMontoBetween(BigDecimal montoMin, BigDecimal montoMax);

    /**
     * Busca transacciones por cliente y tipo
     * @param clienteId ID del cliente
     * @param tipoTransaccion tipo de transacción
     * @return lista de transacciones filtradas
     */
    List<Transaccion> findByClienteIdAndTipoTransaccion(Long clienteId, String tipoTransaccion);

    /**
     * Busca transacciones por cliente y estado
     * @param clienteId ID del cliente
     * @param estado estado de la transacción
     * @return lista de transacciones filtradas
     */
    List<Transaccion> findByClienteIdAndEstado(Long clienteId, String estado);

    /**
     * Suma el monto total de transacciones por cliente
     * @param clienteId ID del cliente
     * @return suma total de montos
     */
    @Query("SELECT SUM(t.monto) FROM Transaccion t WHERE t.cliente.id = :clienteId AND t.estado = 'COMPLETADA'")
    BigDecimal sumMontoByClienteId(@Param("clienteId") Long clienteId);

    /**
     * Cuenta transacciones por cliente y tipo
     * @param clienteId ID del cliente
     * @param tipoTransaccion tipo de transacción
     * @return número de transacciones
     */
    long countByClienteIdAndTipoTransaccion(Long clienteId, String tipoTransaccion);

    /**
     * Obtiene las últimas N transacciones de un cliente
     * @param clienteId ID del cliente
     * @param limit número máximo de resultados
     * @return lista de las últimas transacciones
     */
    @Query("SELECT t FROM Transaccion t WHERE t.cliente.id = :clienteId ORDER BY t.fechaTransaccion DESC")
    List<Transaccion> findTopTransaccionesByClienteId(@Param("clienteId") Long clienteId, org.springframework.data.domain.Pageable pageable);
}
