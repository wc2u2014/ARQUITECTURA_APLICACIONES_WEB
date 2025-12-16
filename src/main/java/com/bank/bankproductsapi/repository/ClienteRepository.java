package com.bank.bankproductsapi.repository;

import com.bank.bankproductsapi.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para la entidad Cliente.
 * Proporciona operaciones de acceso a datos para clientes del banco.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Busca cliente por número de identificación
     * @param numeroIdentificacion número de identificación
     * @return Optional con el cliente encontrado
     */
    Optional<Cliente> findByNumeroIdentificacion(String numeroIdentificacion);

    /**
     * Busca clientes por nombre (contiene el texto)
     * @param nombre texto a buscar en el nombre
     * @return lista de clientes que contienen el texto
     */
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Busca clientes por apellidos (contiene el texto)
     * @param apellidos texto a buscar en los apellidos
     * @return lista de clientes que contienen el texto
     */
    List<Cliente> findByApellidosContainingIgnoreCase(String apellidos);

    /**
     * Busca clientes por email
     * @param email dirección de correo electrónico
     * @return Optional con el cliente encontrado
     */
    Optional<Cliente> findByEmail(String email);

    /**
     * Busca clientes con ingreso mensual en un rango
     * @param ingresoMin ingreso mínimo
     * @param ingresoMax ingreso máximo
     * @return lista de clientes en el rango de ingresos
     */
    List<Cliente> findByIngresoMensualBetween(BigDecimal ingresoMin, BigDecimal ingresoMax);

    /**
     * Busca clientes activos
     * @return lista de clientes activos
     */
    List<Cliente> findByActivoTrue();

    /**
     * Busca clientes por nombre completo
     * @param nombre nombre del cliente
     * @param apellidos apellidos del cliente
     * @return lista de clientes con el nombre completo
     */
    List<Cliente> findByNombreAndApellidos(String nombre, String apellidos);

    /**
     * Cuenta clientes por tipo de identificación
     * @param tipoIdentificacion tipo de identificación
     * @return número de clientes con ese tipo de identificación
     */
    long countByTipoIdentificacion(String tipoIdentificacion);

    /**
     * Busca clientes con productos contratados de un tipo específico
     * @param tipoProducto tipo de producto bancario
     * @return lista de clientes con ese tipo de producto
     */
    @Query("SELECT DISTINCT c FROM Cliente c JOIN c.productosContratados p WHERE p.tipoProducto = :tipoProducto")
    List<Cliente> findClientesByTipoProductoContratado(@Param("tipoProducto") String tipoProducto);

    /**
     * Verifica si existe un cliente con el número de identificación
     * @param numeroIdentificacion número de identificación
     * @return true si existe
     */
    boolean existsByNumeroIdentificacion(String numeroIdentificacion);
}
