package com.bank.bankproductsapi.repository;

import com.bank.bankproductsapi.model.ProductoBancario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

/**
 * Repositorio JPA para la entidad ProductoBancario.
 * Proporciona operaciones CRUD básicas y avanzadas para acceder
 * a los datos de productos bancarios en la base de datos MySQL.
 * Extiende JpaRepository para heredar métodos como save, findById, findAll, delete, etc.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Repository
public interface ProductoBancarioRepository extends JpaRepository<ProductoBancario, Long> {

    /**
     * Busca productos por tipo
     * @param tipoProducto el tipo de producto a buscar
     * @return lista de productos del tipo especificado
     */
    List<ProductoBancario> findByTipoProducto(String tipoProducto);

    /**
     * Busca productos por rango de tasa de interés
     * @param tasaMin tasa mínima
     * @param tasaMax tasa máxima
     * @return lista de productos en el rango de tasas
     */
    List<ProductoBancario> findByTasaInteresBetween(BigDecimal tasaMin, BigDecimal tasaMax);

    /**
     * Busca productos por nombre (contiene el texto)
     * @param nombre texto a buscar en el nombre
     * @return lista de productos que contienen el texto
     */
    List<ProductoBancario> findByNombreProductoContainingIgnoreCase(String nombre);

    /**
     * Busca productos por tipo ordenados por tasa de interés descendente
     * @param tipoProducto el tipo de producto
     * @return lista ordenada por tasa descendente
     */
    List<ProductoBancario> findByTipoProductoOrderByTasaInteresDesc(String tipoProducto);

    /**
     * Verifica si existe un producto con el nombre especificado
     * @param nombreProducto nombre a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByNombreProducto(String nombreProducto);

}
