//package com.bank.bankproductsapi.service;
//
//import com.bank.bankproductsapi.dto.ProductoBancarioRequestDTO;
//import com.bank.bankproductsapi.dto.ProductoBancarioResponseDTO;
//import com.bank.bankproductsapi.dto.ProductoBancarioSearchDTO;
//import com.bank.bankproductsapi.model.ProductoBancario;
//import com.bank.bankproductsapi.repository.ProductoBancarioRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//
//import java.math.BigDecimal;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.Mockito.*;
//
///**
// * Pruebas unitarias para ProductoBancarioServiceImpl.
// * Utiliza Mockito para simular dependencias y verificar comportamiento.
// *
// * @author Equipo de Desarrollo Bancario
// * @version 1.0.0
// */
//@ExtendWith(MockitoExtension.class)
//@DisplayName("Tests para ProductoBancarioServiceImpl")
//class ProductoBancarioServiceImplTest {
//
//    @Mock
//    private ProductoBancarioRepository repository;
//
//    @InjectMocks
//    private ProductoBancarioServiceImpl service;
//
//    private ProductoBancarioRequestDTO requestDTO;
//    private ProductoBancario producto;
//    private ProductoBancario producto2;
//
//    @BeforeEach
//    void setUp() {
//        // Configurar DTO de solicitud
//        requestDTO = new ProductoBancarioRequestDTO();
//        requestDTO.setNombreProducto("Cuenta de Ahorros Premium");
//        requestDTO.setDescripcion("Cuenta premium con altas tasas de interés");
//        requestDTO.setTasaInteres(new BigDecimal("2.75"));
//        requestDTO.setTipoProducto("AHORRO");
//        requestDTO.setMontoMinimo(new BigDecimal("500000.00"));
//        requestDTO.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Configurar entidad de producto
//        producto = new ProductoBancario();
//        producto.setId(1L);
//        producto.setNombreProducto("Cuenta de Ahorros Premium");
//        producto.setDescripcion("Cuenta premium con altas tasas de interés");
//        producto.setTasaInteres(new BigDecimal("2.75"));
//        producto.setTipoProducto("AHORRO");
//        producto.setMontoMinimo(new BigDecimal("500000.00"));
//        producto.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Configurar segundo producto para listas
//        producto2 = new ProductoBancario();
//        producto2.setId(2L);
//        producto2.setNombreProducto("Tarjeta de Crédito Gold");
//        producto2.setDescripcion("Tarjeta con beneficios exclusivos");
//        producto2.setTasaInteres(new BigDecimal("18.50"));
//        producto2.setTipoProducto("CREDITO");
//        producto2.setMontoMinimo(new BigDecimal("1000000.00"));
//        producto2.setMontoMaximo(new BigDecimal("50000000.00"));
//    }
//
//    // =====================================================
//    // TESTS PARA CREAR PRODUCTO
//    // =====================================================
//
//    @Test
//    @DisplayName("Crear producto con datos válidos debe retornar producto creado")
//    void crearProducto_ConDatosValidos_DebeRetornarProductoCreado() {
//        // Arrange
//        when(repository.save(any(ProductoBancario.class))).thenReturn(producto);
//
//        // Act
//        ProductoBancarioResponseDTO resultado = service.crearProducto(requestDTO);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1L, resultado.getId());
//        assertEquals("Cuenta de Ahorros Premium", resultado.getNombreProducto());
//        assertEquals(new BigDecimal("2.75"), resultado.getTasaInteres());
//        assertEquals("AHORRO", resultado.getTipoProducto());
//
//        verify(repository, times(1)).save(any(ProductoBancario.class));
//    }
//
//    @Test
//    @DisplayName("Crear producto con monto mínimo mayor que máximo debe lanzar excepción")
//    void crearProducto_ConMontoMinimoMayorQueMaximo_DebeLanzarExcepcion() {
//        // Arrange
//        requestDTO.setMontoMinimo(new BigDecimal("30000000.00"));
//        requestDTO.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//            IllegalArgumentException.class,
//            () -> service.crearProducto(requestDTO)
//        );
//
//        assertEquals("El monto mínimo debe ser menor que el monto máximo", exception.getMessage());
//        verify(repository, never()).save(any(ProductoBancario.class));
//    }
//
//    @Test
//    @DisplayName("Crear producto con montos iguales debe lanzar excepción")
//    void crearProducto_ConMontosIguales_DebeLanzarExcepcion() {
//        // Arrange
//        requestDTO.setMontoMinimo(new BigDecimal("25000000.00"));
//        requestDTO.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//            IllegalArgumentException.class,
//            () -> service.crearProducto(requestDTO)
//        );
//
//        assertEquals("El monto mínimo debe ser menor que el monto máximo", exception.getMessage());
//    }
//
//    // =====================================================
//    // TESTS PARA OBTENER PRODUCTOS
//    // =====================================================
//
//    @Test
//    @DisplayName("Obtener todos los productos debe retornar lista de productos")
//    void obtenerProductos_DebeRetornarListaDeProductos() {
//        // Arrange
//        List<ProductoBancario> productos = Arrays.asList(producto, producto2);
//        when(repository.findAll()).thenReturn(productos);
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.obtenerProductos();
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(2, resultado.size());
//        assertEquals("Cuenta de Ahorros Premium", resultado.get(0).getNombreProducto());
//        assertEquals("Tarjeta de Crédito Gold", resultado.get(1).getNombreProducto());
//
//        verify(repository, times(1)).findAll();
//    }
//
//    @Test
//    @DisplayName("Obtener productos cuando no hay ninguno debe retornar lista vacía")
//    void obtenerProductos_CuandoNoHayProductos_DebeRetornarListaVacia() {
//        // Arrange
//        when(repository.findAll()).thenReturn(Arrays.asList());
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.obtenerProductos();
//
//        // Assert
//        assertNotNull(resultado);
//        assertTrue(resultado.isEmpty());
//        verify(repository, times(1)).findAll();
//    }
//
//    @Test
//    @DisplayName("Obtener producto por ID existente debe retornar producto")
//    void obtenerProductoPorId_ConIdExistente_DebeRetornarProducto() {
//        // Arrange
//        when(repository.findById(1L)).thenReturn(Optional.of(producto));
//
//        // Act
//        ProductoBancarioResponseDTO resultado = service.obtenerProductoPorId(1L);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1L, resultado.getId());
//        assertEquals("Cuenta de Ahorros Premium", resultado.getNombreProducto());
//
//        verify(repository, times(1)).findById(1L);
//    }
//
//    @Test
//    @DisplayName("Obtener producto por ID no existente debe lanzar excepción")
//    void obtenerProductoPorId_ConIdNoExistente_DebeLanzarExcepcion() {
//        // Arrange
//        when(repository.findById(999L)).thenReturn(Optional.empty());
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//            IllegalArgumentException.class,
//            () -> service.obtenerProductoPorId(999L)
//        );
//
//        assertTrue(exception.getMessage().contains("Producto bancario no encontrado con ID: 999"));
//        verify(repository, times(1)).findById(999L);
//    }
//
//    // =====================================================
//    // TESTS PARA ACTUALIZAR PRODUCTO
//    // =====================================================
//
//    @Test
//    @DisplayName("Actualizar producto existente con datos válidos debe retornar producto actualizado")
//    void actualizarProducto_ConDatosValidos_DebeRetornarProductoActualizado() {
//        // Arrange
//        when(repository.findById(1L)).thenReturn(Optional.of(producto));
//        when(repository.save(any(ProductoBancario.class))).thenReturn(producto);
//
//        requestDTO.setNombreProducto("Cuenta de Ahorros Premium ACTUALIZADA");
//        requestDTO.setTasaInteres(new BigDecimal("3.00"));
//
//        // Act
//        ProductoBancarioResponseDTO resultado = service.actualizarProducto(1L, requestDTO);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1L, resultado.getId());
//        assertEquals("Cuenta de Ahorros Premium ACTUALIZADA", resultado.getNombreProducto());
//        assertEquals(new BigDecimal("3.00"), resultado.getTasaInteres());
//
//        verify(repository, times(1)).findById(1L);
//        verify(repository, times(1)).save(any(ProductoBancario.class));
//    }
//
//    @Test
//    @DisplayName("Actualizar producto no existente debe lanzar excepción")
//    void actualizarProducto_ConIdNoExistente_DebeLanzarExcepcion() {
//        // Arrange
//        when(repository.findById(999L)).thenReturn(Optional.empty());
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//            IllegalArgumentException.class,
//            () -> service.actualizarProducto(999L, requestDTO)
//        );
//
//        assertTrue(exception.getMessage().contains("Producto bancario no encontrado con ID: 999"));
//        verify(repository, times(1)).findById(999L);
//        verify(repository, never()).save(any(ProductoBancario.class));
//    }
//
//    @Test
//    @DisplayName("Actualizar producto con montos inválidos debe lanzar excepción")
//    void actualizarProducto_ConMontosInvalidos_DebeLanzarExcepcion() {
//        // Arrange - No hay stub porque la validación falla antes de buscar en BD
//        requestDTO.setMontoMinimo(new BigDecimal("30000000.00"));
//        requestDTO.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//            IllegalArgumentException.class,
//            () -> service.actualizarProducto(1L, requestDTO)
//        );
//
//        assertEquals("El monto mínimo debe ser menor que el monto máximo", exception.getMessage());
//        verify(repository, never()).save(any(ProductoBancario.class));
//    }
//
//    // =====================================================
//    // TESTS PARA ELIMINAR PRODUCTO
//    // =====================================================
//
//    @Test
//    @DisplayName("Eliminar producto existente debe ejecutarse sin errores")
//    void eliminarProducto_ConIdExistente_DebeEjecutarseSinErrores() {
//        // Arrange
//        when(repository.existsById(1L)).thenReturn(true);
//        doNothing().when(repository).deleteById(1L);
//
//        // Act
//        assertDoesNotThrow(() -> service.eliminarProducto(1L));
//
//        // Assert
//        verify(repository, times(1)).existsById(1L);
//        verify(repository, times(1)).deleteById(1L);
//    }
//
//    @Test
//    @DisplayName("Eliminar producto no existente debe lanzar excepción")
//    void eliminarProducto_ConIdNoExistente_DebeLanzarExcepcion() {
//        // Arrange
//        when(repository.existsById(999L)).thenReturn(false);
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(
//            IllegalArgumentException.class,
//            () -> service.eliminarProducto(999L)
//        );
//
//        assertTrue(exception.getMessage().contains("Producto bancario no encontrado con ID: 999"));
//        verify(repository, times(1)).existsById(999L);
//        verify(repository, never()).deleteById(anyLong());
//    }
//
//    // =====================================================
//    // TESTS PARA BÚSQUEDA
//    // =====================================================
//
//    @Test
//    @DisplayName("Buscar por tipo debe retornar productos del tipo especificado")
//    void buscarPorTipo_ConTipoValido_DebeRetornarProductosFiltrados() {
//        // Arrange
//        List<ProductoBancario> productos = Arrays.asList(producto);
//        when(repository.findByTipoProducto("AHORRO")).thenReturn(productos);
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.buscarPorTipo("AHORRO");
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1, resultado.size());
//        assertEquals("AHORRO", resultado.get(0).getTipoProducto());
//
//        verify(repository, times(1)).findByTipoProducto("AHORRO");
//    }
//
//    @Test
//    @DisplayName("Buscar por nombre debe retornar productos que contienen el texto")
//    void buscarPorNombre_ConTextoValido_DebeRetornarProductosFiltrados() {
//        // Arrange
//        List<ProductoBancario> productos = Arrays.asList(producto);
//        when(repository.findByNombreProductoContainingIgnoreCase("Premium")).thenReturn(productos);
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.buscarPorNombre("Premium");
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1, resultado.size());
//        assertTrue(resultado.get(0).getNombreProducto().contains("Premium"));
//
//        verify(repository, times(1)).findByNombreProductoContainingIgnoreCase("Premium");
//    }
//
//    @Test
//    @DisplayName("Buscar por rango de tasa debe retornar productos en el rango")
//    void buscarPorRangoTasa_ConRangoValido_DebeRetornarProductosFiltrados() {
//        // Arrange
//        List<ProductoBancario> productos = Arrays.asList(producto);
//        BigDecimal tasaMin = new BigDecimal("2.00");
//        BigDecimal tasaMax = new BigDecimal("5.00");
//        when(repository.findByTasaInteresBetween(tasaMin, tasaMax)).thenReturn(productos);
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.buscarPorRangoTasa(tasaMin, tasaMax);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1, resultado.size());
//        assertTrue(resultado.get(0).getTasaInteres().compareTo(tasaMin) >= 0);
//        assertTrue(resultado.get(0).getTasaInteres().compareTo(tasaMax) <= 0);
//
//        verify(repository, times(1)).findByTasaInteresBetween(tasaMin, tasaMax);
//    }
//
//    @Test
//    @DisplayName("Búsqueda avanzada con múltiples criterios debe aplicar todos los filtros")
//    void buscarAvanzado_ConMultiplesCriterios_DebeAplicarTodosFiltros() {
//        // Arrange
//        ProductoBancarioSearchDTO searchDTO = new ProductoBancarioSearchDTO();
//        searchDTO.setTipoProducto("AHORRO");
//        searchDTO.setNombreProducto("Premium");
//        searchDTO.setTasaInteresMin(new BigDecimal("2.00"));
//        searchDTO.setTasaInteresMax(new BigDecimal("5.00"));
//
//        List<ProductoBancario> todosProductos = Arrays.asList(producto, producto2);
//        when(repository.findAll()).thenReturn(todosProductos);
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.buscarAvanzado(searchDTO);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(1, resultado.size());
//        assertEquals("AHORRO", resultado.get(0).getTipoProducto());
//        assertTrue(resultado.get(0).getNombreProducto().contains("Premium"));
//
//        verify(repository, times(1)).findAll();
//    }
//
//    @Test
//    @DisplayName("Búsqueda avanzada sin criterios debe retornar todos los productos")
//    void buscarAvanzado_SinCriterios_DebeRetornarTodosLosProductos() {
//        // Arrange
//        ProductoBancarioSearchDTO searchDTO = new ProductoBancarioSearchDTO();
//        List<ProductoBancario> productos = Arrays.asList(producto, producto2);
//        when(repository.findAll()).thenReturn(productos);
//
//        // Act
//        List<ProductoBancarioResponseDTO> resultado = service.buscarAvanzado(searchDTO);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(2, resultado.size());
//        verify(repository, times(1)).findAll();
//    }
//
//    // =====================================================
//    // TESTS PARA PAGINACIÓN
//    // =====================================================
//
//    @Test
//    @DisplayName("Obtener productos paginados debe retornar página correcta")
//    void obtenerProductosPaginados_ConPaginacionValida_DebeRetornarPagina() {
//        // Arrange
//        Pageable pageable = PageRequest.of(0, 10);
//        List<ProductoBancario> productos = Arrays.asList(producto, producto2);
//        Page<ProductoBancario> page = new PageImpl<>(productos, pageable, productos.size());
//        when(repository.findAll(pageable)).thenReturn(page);
//
//        // Act
//        Page<ProductoBancarioResponseDTO> resultado = service.obtenerProductosPaginados(pageable);
//
//        // Assert
//        assertNotNull(resultado);
//        assertEquals(2, resultado.getContent().size());
//        assertEquals(0, resultado.getNumber());
//        assertEquals(2, resultado.getTotalElements());
//
//        verify(repository, times(1)).findAll(pageable);
//    }
//
//    // =====================================================
//    // TESTS PARA ESTADÍSTICAS
//    // =====================================================
//
//    @Test
//    @DisplayName("Contar productos debe retornar número correcto")
//    void contarProductos_DebeRetornarNumeroTotal() {
//        // Arrange
//        when(repository.count()).thenReturn(10L);
//
//        // Act
//        long resultado = service.contarProductos();
//
//        // Assert
//        assertEquals(10L, resultado);
//        verify(repository, times(1)).count();
//    }
//
//    @Test
//    @DisplayName("Contar productos por tipo debe retornar número correcto")
//    void contarProductosPorTipo_ConTipoValido_DebeRetornarNumeroFiltrado() {
//        // Arrange
//        List<ProductoBancario> productos = Arrays.asList(producto);
//        when(repository.findByTipoProducto("AHORRO")).thenReturn(productos);
//
//        // Act
//        long resultado = service.contarProductosPorTipo("AHORRO");
//
//        // Assert
//        assertEquals(1L, resultado);
//        verify(repository, times(1)).findByTipoProducto("AHORRO");
//    }
//
//    @Test
//    @DisplayName("Contar productos por tipo sin resultados debe retornar cero")
//    void contarProductosPorTipo_SinResultados_DebeRetornarCero() {
//        // Arrange
//        when(repository.findByTipoProducto("TIPO_INEXISTENTE")).thenReturn(Arrays.asList());
//
//        // Act
//        long resultado = service.contarProductosPorTipo("TIPO_INEXISTENTE");
//
//        // Assert
//        assertEquals(0L, resultado);
//        verify(repository, times(1)).findByTipoProducto("TIPO_INEXISTENTE");
//    }
//}
