//package com.bank.bankproductsapi.controller;
//
//import com.bank.bankproductsapi.dto.ProductoBancarioRequestDTO;
//import com.bank.bankproductsapi.dto.ProductoBancarioResponseDTO;
//import com.bank.bankproductsapi.dto.ProductoBancarioSearchDTO;
//import com.bank.bankproductsapi.service.ProductoBancarioService;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.math.BigDecimal;
//import java.util.Arrays;
//import java.util.List;
//
//import static org.hamcrest.Matchers.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
///**
// * Pruebas de integración para ProductoBancarioController.
// * Utiliza MockMvc para simular peticiones HTTP.
// *
// * @author Equipo de Desarrollo Bancario
// * @version 1.0.0
// */
//@WebMvcTest(ProductoBancarioController.class)
//@DisplayName("Tests para ProductoBancarioController")
//class ProductoBancarioControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private ProductoBancarioService service;
//
//    private ProductoBancarioRequestDTO requestDTO;
//    private ProductoBancarioResponseDTO responseDTO;
//    private ProductoBancarioResponseDTO responseDTO2;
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
//        // Configurar DTO de respuesta
//        responseDTO = new ProductoBancarioResponseDTO();
//        responseDTO.setId(1L);
//        responseDTO.setNombreProducto("Cuenta de Ahorros Premium");
//        responseDTO.setDescripcion("Cuenta premium con altas tasas de interés");
//        responseDTO.setTasaInteres(new BigDecimal("2.75"));
//        responseDTO.setTipoProducto("AHORRO");
//        responseDTO.setMontoMinimo(new BigDecimal("500000.00"));
//        responseDTO.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Segundo producto para listas
//        responseDTO2 = new ProductoBancarioResponseDTO();
//        responseDTO2.setId(2L);
//        responseDTO2.setNombreProducto("Tarjeta de Crédito Gold");
//        responseDTO2.setDescripcion("Tarjeta con beneficios exclusivos");
//        responseDTO2.setTasaInteres(new BigDecimal("18.50"));
//        responseDTO2.setTipoProducto("CREDITO");
//        responseDTO2.setMontoMinimo(new BigDecimal("1000000.00"));
//        responseDTO2.setMontoMaximo(new BigDecimal("50000000.00"));
//    }
//
//    // =====================================================
//    // TESTS PARA CREAR PRODUCTO (POST)
//    // =====================================================
//
//    @Test
//    @DisplayName("POST /api/bank/products - Crear producto con datos válidos debe retornar 201")
//    void crearProducto_ConDatosValidos_DebeRetornar201() throws Exception {
//        // Arrange
//        when(service.crearProducto(any(ProductoBancarioRequestDTO.class))).thenReturn(responseDTO);
//
//        // Act & Assert
//        mockMvc.perform(post("/api/bank/products")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(requestDTO)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.id").value(1))
//                .andExpect(jsonPath("$.nombreProducto").value("Cuenta de Ahorros Premium"))
//                .andExpect(jsonPath("$.tasaInteres").value(2.75))
//                .andExpect(jsonPath("$.tipoProducto").value("AHORRO"));
//
//        verify(service, times(1)).crearProducto(any(ProductoBancarioRequestDTO.class));
//    }
//
//    @Test
//    @DisplayName("POST /api/bank/products - Crear producto sin nombre debe retornar 400")
//    void crearProducto_SinNombre_DebeRetornar400() throws Exception {
//        // Arrange
//        requestDTO.setNombreProducto(null);
//
//        // Act & Assert
//        mockMvc.perform(post("/api/bank/products")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(requestDTO)))
//                .andExpect(status().isBadRequest());
//
//        verify(service, never()).crearProducto(any(ProductoBancarioRequestDTO.class));
//    }
//
//    @Test
//    @DisplayName("POST /api/bank/products - Crear producto con tasa negativa debe retornar 400")
//    void crearProducto_ConTasaNegativa_DebeRetornar400() throws Exception {
//        // Arrange
//        requestDTO.setTasaInteres(new BigDecimal("-1.00"));
//
//        // Act & Assert
//        mockMvc.perform(post("/api/bank/products")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(requestDTO)))
//                .andExpect(status().isBadRequest());
//
//        verify(service, never()).crearProducto(any(ProductoBancarioRequestDTO.class));
//    }
//
//    // =====================================================
//    // TESTS PARA OBTENER PRODUCTOS (GET)
//    // =====================================================
//
//    @Test
//    @DisplayName("GET /api/bank/products - Obtener todos los productos debe retornar 200")
//    void obtenerProductos_DebeRetornar200ConLista() throws Exception {
//        // Arrange
//        List<ProductoBancarioResponseDTO> productos = Arrays.asList(responseDTO, responseDTO2);
//        when(service.obtenerProductos()).thenReturn(productos);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", hasSize(2)))
//                .andExpect(jsonPath("$[0].id").value(1))
//                .andExpect(jsonPath("$[0].nombreProducto").value("Cuenta de Ahorros Premium"))
//                .andExpect(jsonPath("$[1].id").value(2))
//                .andExpect(jsonPath("$[1].nombreProducto").value("Tarjeta de Crédito Gold"));
//
//        verify(service, times(1)).obtenerProductos();
//    }
//
//    @Test
//    @DisplayName("GET /api/bank/products/{id} - Obtener producto por ID existente debe retornar 200")
//    void obtenerProductoPorId_ConIdExistente_DebeRetornar200() throws Exception {
//        // Arrange
//        when(service.obtenerProductoPorId(1L)).thenReturn(responseDTO);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1))
//                .andExpect(jsonPath("$.nombreProducto").value("Cuenta de Ahorros Premium"));
//
//        verify(service, times(1)).obtenerProductoPorId(1L);
//    }
//
//    @Test
//    @DisplayName("GET /api/bank/products/{id} - Obtener producto por ID no existente debe retornar 400")
//    void obtenerProductoPorId_ConIdNoExistente_DebeRetornar400() throws Exception {
//        // Arrange
//        when(service.obtenerProductoPorId(999L))
//                .thenThrow(new IllegalArgumentException("Producto bancario no encontrado con ID: 999"));
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/999"))
//                .andExpect(status().isBadRequest());
//
//        verify(service, times(1)).obtenerProductoPorId(999L);
//    }
//
//    // =====================================================
//    // TESTS PARA ACTUALIZAR PRODUCTO (PUT)
//    // =====================================================
//
//    @Test
//    @DisplayName("PUT /api/bank/products/{id} - Actualizar producto existente debe retornar 200")
//    void actualizarProducto_ConDatosValidos_DebeRetornar200() throws Exception {
//        // Arrange
//        responseDTO.setNombreProducto("Cuenta de Ahorros Premium ACTUALIZADA");
//        when(service.actualizarProducto(anyLong(), any(ProductoBancarioRequestDTO.class)))
//                .thenReturn(responseDTO);
//
//        // Act & Assert
//        mockMvc.perform(put("/api/bank/products/1")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(requestDTO)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1))
//                .andExpect(jsonPath("$.nombreProducto").value("Cuenta de Ahorros Premium ACTUALIZADA"));
//
//        verify(service, times(1)).actualizarProducto(anyLong(), any(ProductoBancarioRequestDTO.class));
//    }
//
//    @Test
//    @DisplayName("PUT /api/bank/products/{id} - Actualizar producto sin descripción debe retornar 400")
//    void actualizarProducto_SinDescripcion_DebeRetornar400() throws Exception {
//        // Arrange
//        requestDTO.setDescripcion(null);
//
//        // Act & Assert
//        mockMvc.perform(put("/api/bank/products/1")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(requestDTO)))
//                .andExpect(status().isBadRequest());
//
//        verify(service, never()).actualizarProducto(anyLong(), any(ProductoBancarioRequestDTO.class));
//    }
//
//    // =====================================================
//    // TESTS PARA ELIMINAR PRODUCTO (DELETE)
//    // =====================================================
//
//    @Test
//    @DisplayName("DELETE /api/bank/products/{id} - Eliminar producto existente debe retornar 204")
//    void eliminarProducto_ConIdExistente_DebeRetornar204() throws Exception {
//        // Arrange
//        doNothing().when(service).eliminarProducto(1L);
//
//        // Act & Assert
//        mockMvc.perform(delete("/api/bank/products/1"))
//                .andExpect(status().isNoContent());
//
//        verify(service, times(1)).eliminarProducto(1L);
//    }
//
//    @Test
//    @DisplayName("DELETE /api/bank/products/{id} - Eliminar producto no existente debe retornar 400")
//    void eliminarProducto_ConIdNoExistente_DebeRetornar400() throws Exception {
//        // Arrange
//        doThrow(new IllegalArgumentException("Producto bancario no encontrado con ID: 999"))
//                .when(service).eliminarProducto(999L);
//
//        // Act & Assert
//        mockMvc.perform(delete("/api/bank/products/999"))
//                .andExpect(status().isBadRequest());
//
//        verify(service, times(1)).eliminarProducto(999L);
//    }
//
//    // =====================================================
//    // TESTS PARA BÚSQUEDA
//    // =====================================================
//
//    @Test
//    @DisplayName("GET /api/bank/products/search/type/{tipo} - Buscar por tipo debe retornar 200")
//    void buscarPorTipo_ConTipoValido_DebeRetornar200() throws Exception {
//        // Arrange
//        List<ProductoBancarioResponseDTO> productos = Arrays.asList(responseDTO);
//        when(service.buscarPorTipo("AHORRO")).thenReturn(productos);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/search/type/AHORRO"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", hasSize(1)))
//                .andExpect(jsonPath("$[0].tipoProducto").value("AHORRO"));
//
//        verify(service, times(1)).buscarPorTipo("AHORRO");
//    }
//
//    @Test
//    @DisplayName("GET /api/bank/products/search/name - Buscar por nombre debe retornar 200")
//    void buscarPorNombre_ConNombreValido_DebeRetornar200() throws Exception {
//        // Arrange
//        List<ProductoBancarioResponseDTO> productos = Arrays.asList(responseDTO);
//        when(service.buscarPorNombre("Premium")).thenReturn(productos);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/search/name")
//                .param("nombre", "Premium"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", hasSize(1)))
//                .andExpect(jsonPath("$[0].nombreProducto", containsString("Premium")));
//
//        verify(service, times(1)).buscarPorNombre("Premium");
//    }
//
//    @Test
//    @DisplayName("GET /api/bank/products/search/rate-range - Buscar por rango debe retornar 200")
//    void buscarPorRangoTasa_ConRangoValido_DebeRetornar200() throws Exception {
//        // Arrange
//        List<ProductoBancarioResponseDTO> productos = Arrays.asList(responseDTO);
//        when(service.buscarPorRangoTasa(any(BigDecimal.class), any(BigDecimal.class)))
//                .thenReturn(productos);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/search/rate-range")
//                .param("min", "2.0")
//                .param("max", "5.0"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", hasSize(1)));
//
//        verify(service, times(1)).buscarPorRangoTasa(any(BigDecimal.class), any(BigDecimal.class));
//    }
//
//    @Test
//    @DisplayName("POST /api/bank/products/search/advanced - Búsqueda avanzada debe retornar 200")
//    void busquedaAvanzada_ConCriteriosValidos_DebeRetornar200() throws Exception {
//        // Arrange
//        ProductoBancarioSearchDTO searchDTO = new ProductoBancarioSearchDTO();
//        searchDTO.setTipoProducto("AHORRO");
//        searchDTO.setTasaInteresMin(new BigDecimal("2.0"));
//
//        List<ProductoBancarioResponseDTO> productos = Arrays.asList(responseDTO);
//        when(service.buscarAvanzado(any(ProductoBancarioSearchDTO.class))).thenReturn(productos);
//
//        // Act & Assert
//        mockMvc.perform(post("/api/bank/products/search/advanced")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(searchDTO)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", hasSize(1)))
//                .andExpect(jsonPath("$[0].tipoProducto").value("AHORRO"));
//
//        verify(service, times(1)).buscarAvanzado(any(ProductoBancarioSearchDTO.class));
//    }
//
//    // =====================================================
//    // TESTS PARA PAGINACIÓN
//    // =====================================================
//
//    @Test
//    @DisplayName("GET /api/bank/products/paged - Obtener productos paginados debe retornar 200")
//    void obtenerProductosPaginados_ConParametrosValidos_DebeRetornar200() throws Exception {
//        // Arrange
//        List<ProductoBancarioResponseDTO> productos = Arrays.asList(responseDTO, responseDTO2);
//        Page<ProductoBancarioResponseDTO> page = new PageImpl<>(productos, PageRequest.of(0, 10), productos.size());
//        when(service.obtenerProductosPaginados(any())).thenReturn(page);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/paged")
//                .param("page", "0")
//                .param("size", "10")
//                .param("sortBy", "id")
//                .param("sortDir", "asc"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content", hasSize(2)))
//                .andExpect(jsonPath("$.totalElements").value(2))
//                .andExpect(jsonPath("$.number").value(0));
//
//        verify(service, times(1)).obtenerProductosPaginados(any());
//    }
//
//    // =====================================================
//    // TESTS PARA ESTADÍSTICAS
//    // =====================================================
//
//    @Test
//    @DisplayName("GET /api/bank/products/stats/count - Contar productos debe retornar 200")
//    void contarProductos_DebeRetornar200() throws Exception {
//        // Arrange
//        when(service.contarProductos()).thenReturn(10L);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/stats/count"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("10"));
//
//        verify(service, times(1)).contarProductos();
//    }
//
//    @Test
//    @DisplayName("GET /api/bank/products/stats/count/{tipo} - Contar por tipo debe retornar 200")
//    void contarProductosPorTipo_ConTipoValido_DebeRetornar200() throws Exception {
//        // Arrange
//        when(service.contarProductosPorTipo("AHORRO")).thenReturn(5L);
//
//        // Act & Assert
//        mockMvc.perform(get("/api/bank/products/stats/count/AHORRO"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("5"));
//
//        verify(service, times(1)).contarProductosPorTipo("AHORRO");
//    }
//}
