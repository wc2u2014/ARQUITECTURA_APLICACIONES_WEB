package com.bank.bankproductsapi.controller;

import com.bank.bankproductsapi.dto.ProductoBancarioRequestDTO;
import com.bank.bankproductsapi.dto.ProductoBancarioResponseDTO;
import com.bank.bankproductsapi.dto.ProductoBancarioSearchDTO;
import com.bank.bankproductsapi.service.ProductoBancarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * Controlador REST para la gestión de productos bancarios.
 * Expone endpoints HTTP RESTful para operaciones CRUD sobre productos bancarios.
 * Incluye validación de entrada, manejo de respuestas HTTP y logging de operaciones.
 * Utiliza DTOs para separación de concerns entre capa de presentación y negocio.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/bank/products")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Productos Bancarios", description = "API para gestión de productos bancarios regulados")
public class ProductoBancarioController {

    private final ProductoBancarioService service;

    @PostMapping
    @Operation(summary = "Crear producto bancario", description = "Registra un nuevo producto bancario en el sistema")
    public ResponseEntity<ProductoBancarioResponseDTO> crearProducto(@Valid @RequestBody ProductoBancarioRequestDTO requestDTO) {
        log.info("Solicitud POST para crear producto bancario");
        ProductoBancarioResponseDTO response = service.crearProducto(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los productos bancarios", description = "Retorna la lista completa de productos bancarios registrados")
    public ResponseEntity<List<ProductoBancarioResponseDTO>> obtenerProductos() {
        log.info("Solicitud GET para obtener todos los productos bancarios");
        List<ProductoBancarioResponseDTO> productos = service.obtenerProductos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto bancario por ID", description = "Retorna los detalles de un producto bancario específico")
    public ResponseEntity<ProductoBancarioResponseDTO> obtenerProductoPorId(@PathVariable Long id) {
        log.info("Solicitud GET para obtener producto bancario con ID: {}", id);
        ProductoBancarioResponseDTO producto = service.obtenerProductoPorId(id);
        return ResponseEntity.ok(producto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto bancario", description = "Modifica los datos de un producto bancario existente")
    public ResponseEntity<ProductoBancarioResponseDTO> actualizarProducto(@PathVariable Long id, @Valid @RequestBody ProductoBancarioRequestDTO requestDTO) {
        log.info("Solicitud PUT para actualizar producto bancario con ID: {}", id);
        ProductoBancarioResponseDTO response = service.actualizarProducto(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto bancario", description = "Elimina un producto bancario del sistema")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        log.info("Solicitud DELETE para eliminar producto bancario con ID: {}", id);
        service.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    // Endpoints de búsqueda avanzada
    @GetMapping("/search/type/{tipoProducto}")
    @Operation(summary = "Buscar por tipo", description = "Busca productos bancarios por tipo específico")
    public ResponseEntity<List<ProductoBancarioResponseDTO>> buscarPorTipo(@PathVariable String tipoProducto) {
        log.info("Solicitud GET para buscar productos por tipo: {}", tipoProducto);
        List<ProductoBancarioResponseDTO> productos = service.buscarPorTipo(tipoProducto);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/search/name")
    @Operation(summary = "Buscar por nombre", description = "Busca productos que contengan el texto especificado en el nombre")
    public ResponseEntity<List<ProductoBancarioResponseDTO>> buscarPorNombre(@RequestParam String nombre) {
        log.info("Solicitud GET para buscar productos por nombre: {}", nombre);
        List<ProductoBancarioResponseDTO> productos = service.buscarPorNombre(nombre);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/search/rate-range")
    @Operation(summary = "Buscar por rango de tasa", description = "Busca productos dentro de un rango de tasas de interés")
    public ResponseEntity<List<ProductoBancarioResponseDTO>> buscarPorRangoTasa(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        log.info("Solicitud GET para buscar productos por rango de tasa: {} - {}", min, max);
        List<ProductoBancarioResponseDTO> productos = service.buscarPorRangoTasa(min, max);
        return ResponseEntity.ok(productos);
    }

    @PostMapping("/search/advanced")
    @Operation(summary = "Búsqueda avanzada", description = "Búsqueda avanzada con múltiples criterios de filtrado")
    public ResponseEntity<List<ProductoBancarioResponseDTO>> busquedaAvanzada(@RequestBody ProductoBancarioSearchDTO searchDTO) {
        log.info("Solicitud POST para búsqueda avanzada: {}", searchDTO);
        List<ProductoBancarioResponseDTO> productos = service.buscarAvanzado(searchDTO);
        return ResponseEntity.ok(productos);
    }

    // Endpoint paginado
    @GetMapping("/paged")
    @Operation(summary = "Obtener productos paginados", description = "Retorna productos bancarios con paginación y ordenamiento")
    public ResponseEntity<Page<ProductoBancarioResponseDTO>> obtenerProductosPaginados(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        log.info("Solicitud GET paginada: página={}, tamaño={}, ordenarPor={}, dirección={}", page, size, sortBy, sortDir);

        Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<ProductoBancarioResponseDTO> productos = service.obtenerProductosPaginados(pageable);
        return ResponseEntity.ok(productos);
    }

    // Endpoints de estadísticas
    @GetMapping("/stats/count")
    @Operation(summary = "Contar productos", description = "Retorna el número total de productos bancarios")
    public ResponseEntity<Long> contarProductos() {
        log.info("Solicitud GET para contar productos");
        long count = service.contarProductos();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/stats/count/{tipoProducto}")
    @Operation(summary = "Contar productos por tipo", description = "Retorna el número de productos de un tipo específico")
    public ResponseEntity<Long> contarProductosPorTipo(@PathVariable String tipoProducto) {
        log.info("Solicitud GET para contar productos por tipo: {}", tipoProducto);
        long count = service.contarProductosPorTipo(tipoProducto);
        return ResponseEntity.ok(count);
    }

}
