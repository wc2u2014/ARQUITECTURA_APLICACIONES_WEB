package com.bank.bankproductsapi.service;

import com.bank.bankproductsapi.dto.ProductoBancarioRequestDTO;
import com.bank.bankproductsapi.dto.ProductoBancarioResponseDTO;
import com.bank.bankproductsapi.dto.ProductoBancarioSearchDTO;
import com.bank.bankproductsapi.exceptions.DatabaseException;
import com.bank.bankproductsapi.exceptions.ProductoBancarioNotFoundException;
import com.bank.bankproductsapi.exceptions.ValidationException;
import com.bank.bankproductsapi.model.ProductoBancario;
import com.bank.bankproductsapi.repository.ProductoBancarioRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de productos bancarios.
 * Contiene la lógica de negocio completa para la gestión de productos bancarios,
 * incluyendo validaciones, logging, transacciones y manejo de errores.
 * Implementa el patrón Service Layer con inyección de dependencias.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductoBancarioServiceImpl implements ProductoBancarioService {

    private final ProductoBancarioRepository repository;

    @Override
    public ProductoBancarioResponseDTO crearProducto(ProductoBancarioRequestDTO requestDTO) {
        log.info("Creando nuevo producto bancario: {}", requestDTO.getNombreProducto());

        validarMontos(requestDTO.getMontoMinimo(), requestDTO.getMontoMaximo());

        ProductoBancario producto = mapToEntity(requestDTO);
        ProductoBancario saved = repository.save(producto);

        log.info("Producto bancario creado con ID: {}", saved.getId());
        return mapToResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoBancarioResponseDTO> obtenerProductos() {
        log.info("Obteniendo todos los productos bancarios");

        List<ProductoBancario> productos = repository.findAll();
        return productos.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoBancarioResponseDTO> obtenerProductosPaginados(Pageable pageable) {
        log.info("Obteniendo productos bancarios paginados: página {}, tamaño {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<ProductoBancario> productosPage = repository.findAll(pageable);
        return productosPage.map(this::mapToResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoBancarioResponseDTO obtenerProductoPorId(Long id) {
        log.info("Obteniendo producto bancario con ID: {}", id);

        ProductoBancario producto = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto bancario no encontrado con ID: " + id));

        return mapToResponseDTO(producto);
    }

    @Override
    public ProductoBancarioResponseDTO actualizarProducto(Long id, ProductoBancarioRequestDTO requestDTO) {
        log.info("Actualizando producto bancario con ID: {}", id);

        validarMontos(requestDTO.getMontoMinimo(), requestDTO.getMontoMaximo());

        ProductoBancario existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto bancario no encontrado con ID: " + id));

        existing.setNombreProducto(requestDTO.getNombreProducto());
        existing.setDescripcion(requestDTO.getDescripcion());
        existing.setTasaInteres(requestDTO.getTasaInteres());
        existing.setTipoProducto(requestDTO.getTipoProducto());
        existing.setMontoMinimo(requestDTO.getMontoMinimo());
        existing.setMontoMaximo(requestDTO.getMontoMaximo());

        ProductoBancario updated = repository.save(existing);
        log.info("Producto bancario actualizado con ID: {}", updated.getId());
        return mapToResponseDTO(updated);
    }

    @Override
    public void eliminarProducto(Long id) {
        log.info("Eliminando producto bancario con ID: {}", id);

        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Producto bancario no encontrado con ID: " + id);
        }

        repository.deleteById(id);
        log.info("Producto bancario eliminado con ID: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoBancarioResponseDTO> buscarPorTipo(String tipoProducto) {
        log.info("Buscando productos por tipo: {}", tipoProducto);

        List<ProductoBancario> productos = repository.findByTipoProducto(tipoProducto);
        return productos.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoBancarioResponseDTO> buscarPorNombre(String nombre) {
        log.info("Buscando productos por nombre: {}", nombre);

        List<ProductoBancario> productos = repository.findByNombreProductoContainingIgnoreCase(nombre);
        return productos.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoBancarioResponseDTO> buscarPorRangoTasa(BigDecimal tasaMin, BigDecimal tasaMax) {
        log.info("Buscando productos por rango de tasa: {} - {}", tasaMin, tasaMax);

        List<ProductoBancario> productos = repository.findByTasaInteresBetween(tasaMin, tasaMax);
        return productos.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoBancarioResponseDTO> buscarAvanzado(ProductoBancarioSearchDTO searchDTO) {
        log.info("Búsqueda avanzada con criterios: {}", searchDTO);

        List<ProductoBancario> productos = repository.findAll();

        // Aplicar filtros dinámicamente
        if (searchDTO.getTipoProducto() != null && !searchDTO.getTipoProducto().trim().isEmpty()) {
            productos = productos.stream()
                    .filter(p -> p.getTipoProducto().equalsIgnoreCase(searchDTO.getTipoProducto()))
                    .collect(Collectors.toList());
        }

        if (searchDTO.getNombreProducto() != null && !searchDTO.getNombreProducto().trim().isEmpty()) {
            productos = productos.stream()
                    .filter(p -> p.getNombreProducto().toLowerCase().contains(searchDTO.getNombreProducto().toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (searchDTO.getTasaInteresMin() != null) {
            productos = productos.stream()
                    .filter(p -> p.getTasaInteres().compareTo(searchDTO.getTasaInteresMin()) >= 0)
                    .collect(Collectors.toList());
        }

        if (searchDTO.getTasaInteresMax() != null) {
            productos = productos.stream()
                    .filter(p -> p.getTasaInteres().compareTo(searchDTO.getTasaInteresMax()) <= 0)
                    .collect(Collectors.toList());
        }

        if (searchDTO.getMontoMinimoMin() != null) {
            productos = productos.stream()
                    .filter(p -> p.getMontoMinimo().compareTo(searchDTO.getMontoMinimoMin()) >= 0)
                    .collect(Collectors.toList());
        }

        if (searchDTO.getMontoMaximoMax() != null) {
            productos = productos.stream()
                    .filter(p -> p.getMontoMaximo().compareTo(searchDTO.getMontoMaximoMax()) <= 0)
                    .collect(Collectors.toList());
        }

        return productos.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public long contarProductos() {
        log.info("Contando total de productos");
        return repository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long contarProductosPorTipo(String tipoProducto) {
        log.info("Contando productos por tipo: {}", tipoProducto);
        return repository.findByTipoProducto(tipoProducto).size();
    }

    private void validarMontos(BigDecimal minimo, BigDecimal maximo) {
        if (minimo.compareTo(maximo) >= 0) {
            throw new IllegalArgumentException("El monto mínimo debe ser menor que el monto máximo");
        }
    }

    private ProductoBancario mapToEntity(ProductoBancarioRequestDTO dto) {
        ProductoBancario producto = new ProductoBancario();
        producto.setNombreProducto(dto.getNombreProducto());
        producto.setDescripcion(dto.getDescripcion());
        producto.setTasaInteres(dto.getTasaInteres());
        producto.setTipoProducto(dto.getTipoProducto());
        producto.setMontoMinimo(dto.getMontoMinimo());
        producto.setMontoMaximo(dto.getMontoMaximo());
        return producto;
    }

    private ProductoBancarioResponseDTO mapToResponseDTO(ProductoBancario producto) {
        ProductoBancarioResponseDTO dto = new ProductoBancarioResponseDTO();
        dto.setId(producto.getId());
        dto.setNombreProducto(producto.getNombreProducto());
        dto.setDescripcion(producto.getDescripcion());
        dto.setTasaInteres(producto.getTasaInteres());
        dto.setTipoProducto(producto.getTipoProducto());
        dto.setMontoMinimo(producto.getMontoMinimo());
        dto.setMontoMaximo(producto.getMontoMaximo());
        return dto;
    }

}
