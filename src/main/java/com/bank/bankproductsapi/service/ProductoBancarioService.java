package com.bank.bankproductsapi.service;

import com.bank.bankproductsapi.dto.ProductoBancarioRequestDTO;
import com.bank.bankproductsapi.dto.ProductoBancarioResponseDTO;
import com.bank.bankproductsapi.dto.ProductoBancarioSearchDTO;
import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * Interfaz del servicio de productos bancarios.
 * Define las operaciones de negocio para la gestión de productos bancarios,
 * siguiendo el patrón de diseño Service Layer. Proporciona abstracción
 * entre el controlador y la lógica de negocio.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
public interface ProductoBancarioService {

    ProductoBancarioResponseDTO crearProducto(ProductoBancarioRequestDTO requestDTO);

    List<ProductoBancarioResponseDTO> obtenerProductos();

    Page<ProductoBancarioResponseDTO> obtenerProductosPaginados(Pageable pageable);

    ProductoBancarioResponseDTO obtenerProductoPorId(Long id);

    ProductoBancarioResponseDTO actualizarProducto(Long id, ProductoBancarioRequestDTO requestDTO);

    void eliminarProducto(Long id);

    // Métodos de búsqueda avanzada
    List<ProductoBancarioResponseDTO> buscarPorTipo(String tipoProducto);

    List<ProductoBancarioResponseDTO> buscarPorNombre(String nombre);

    List<ProductoBancarioResponseDTO> buscarPorRangoTasa(BigDecimal tasaMin, BigDecimal tasaMax);

    List<ProductoBancarioResponseDTO> buscarAvanzado(ProductoBancarioSearchDTO searchDTO);

    // Estadísticas
    long contarProductos();

    long contarProductosPorTipo(String tipoProducto);

}
