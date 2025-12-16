//package com.bank.bankproductsapi.repository;
//
//import com.bank.bankproductsapi.model.ProductoBancario;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//
//import java.math.BigDecimal;
//import java.util.List;
//
//import org.springframework.test.context.ActiveProfiles;
//
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * Pruebas de integración para ProductoBancarioRepository.
// * Utiliza una base de datos H2 en memoria para las pruebas.
// *
// * @author Equipo de Desarrollo Bancario
// * @version 1.0.0
// */
//@DataJpaTest
//@ActiveProfiles("test")
//@DisplayName("Tests para ProductoBancarioRepository")
//class ProductoBancarioRepositoryTest {
//
//    @Autowired
//    private ProductoBancarioRepository repository;
//
//    @Autowired
//    private TestEntityManager entityManager;
//
//    private ProductoBancario productoAhorro;
//    private ProductoBancario productoCredito;
//    private ProductoBancario productoInversion;
//
//    @BeforeEach
//    void setUp() {
//        // No es necesario limpiar - @DataJpaTest hace rollback automático
//
//        // Crear producto de ahorro
//        productoAhorro = new ProductoBancario();
//        productoAhorro.setNombreProducto("Cuenta de Ahorros Premium");
//        productoAhorro.setDescripcion("Cuenta premium con altas tasas");
//        productoAhorro.setTasaInteres(new BigDecimal("2.75"));
//        productoAhorro.setTipoProducto("AHORRO");
//        productoAhorro.setMontoMinimo(new BigDecimal("500000.00"));
//        productoAhorro.setMontoMaximo(new BigDecimal("25000000.00"));
//
//        // Crear producto de crédito
//        productoCredito = new ProductoBancario();
//        productoCredito.setNombreProducto("Tarjeta de Crédito Gold");
//        productoCredito.setDescripcion("Tarjeta con beneficios exclusivos");
//        productoCredito.setTasaInteres(new BigDecimal("18.50"));
//        productoCredito.setTipoProducto("CREDITO");
//        productoCredito.setMontoMinimo(new BigDecimal("1000000.00"));
//        productoCredito.setMontoMaximo(new BigDecimal("50000000.00"));
//
//        // Crear producto de inversión
//        productoInversion = new ProductoBancario();
//        productoInversion.setNombreProducto("CDT 6 meses");
//        productoInversion.setDescripcion("Certificado de depósito a término");
//        productoInversion.setTasaInteres(new BigDecimal("5.25"));
//        productoInversion.setTipoProducto("INVERSION");
//        productoInversion.setMontoMinimo(new BigDecimal("1000000.00"));
//        productoInversion.setMontoMaximo(new BigDecimal("100000000.00"));
//
//        // Persistir productos
//        entityManager.persist(productoAhorro);
//        entityManager.persist(productoCredito);
//        entityManager.persist(productoInversion);
//        entityManager.flush();
//    }
//
//    // =====================================================
//    // TESTS PARA OPERACIONES CRUD BÁSICAS
//    // =====================================================
//
//    @Test
//    @DisplayName("Guardar producto debe asignar ID y persistir en BD")
//    void guardar_DebeAsignarIdYPersistir() {
//        // Arrange
//        ProductoBancario nuevoProducto = new ProductoBancario();
//        nuevoProducto.setNombreProducto("Crédito Hipotecario");
//        nuevoProducto.setDescripcion("Crédito para vivienda");
//        nuevoProducto.setTasaInteres(new BigDecimal("12.50"));
//        nuevoProducto.setTipoProducto("CREDITO");
//        nuevoProducto.setMontoMinimo(new BigDecimal("10000000.00"));
//        nuevoProducto.setMontoMaximo(new BigDecimal("500000000.00"));
//
//        // Act
//        ProductoBancario guardado = repository.save(nuevoProducto);
//
//        // Assert
//        assertNotNull(guardado.getId());
//        assertEquals("Crédito Hipotecario", guardado.getNombreProducto());
//
//        ProductoBancario encontrado = entityManager.find(ProductoBancario.class, guardado.getId());
//        assertNotNull(encontrado);
//        assertEquals("Crédito Hipotecario", encontrado.getNombreProducto());
//    }
//
//    @Test
//    @DisplayName("Buscar todos debe retornar todos los productos")
//    void findAll_DebeRetornarTodosLosProductos() {
//        // Act
//        List<ProductoBancario> productos = repository.findAll();
//
//        // Assert
//        assertNotNull(productos);
//        assertEquals(3, productos.size());
//    }
//
//    @Test
//    @DisplayName("Buscar por ID existente debe retornar el producto")
//    void findById_ConIdExistente_DebeRetornarProducto() {
//        // Act
//        ProductoBancario encontrado = repository.findById(productoAhorro.getId()).orElse(null);
//
//        // Assert
//        assertNotNull(encontrado);
//        assertEquals("Cuenta de Ahorros Premium", encontrado.getNombreProducto());
//        assertEquals(productoAhorro.getId(), encontrado.getId());
//    }
//
//    @Test
//    @DisplayName("Buscar por ID no existente debe retornar vacío")
//    void findById_ConIdNoExistente_DebeRetornarVacio() {
//        // Act
//        ProductoBancario encontrado = repository.findById(999L).orElse(null);
//
//        // Assert
//        assertNull(encontrado);
//    }
//
//    @Test
//    @DisplayName("Eliminar producto debe removerlo de la BD")
//    void delete_DebeRemoverProducto() {
//        // Arrange
//        Long id = productoAhorro.getId();
//
//        // Act
//        repository.deleteById(id);
//        entityManager.flush();
//
//        // Assert
//        ProductoBancario encontrado = entityManager.find(ProductoBancario.class, id);
//        assertNull(encontrado);
//
//        List<ProductoBancario> productos = repository.findAll();
//        assertEquals(2, productos.size());
//    }
//
//    // =====================================================
//    // TESTS PARA QUERIES PERSONALIZADAS
//    // =====================================================
//
//    @Test
//    @DisplayName("Buscar por tipo de producto debe retornar productos filtrados")
//    void findByTipoProducto_DebeRetornarProductosFiltrados() {
//        // Act
//        List<ProductoBancario> productosAhorro = repository.findByTipoProducto("AHORRO");
//        List<ProductoBancario> productosCredito = repository.findByTipoProducto("CREDITO");
//
//        // Assert
//        assertEquals(1, productosAhorro.size());
//        assertEquals("Cuenta de Ahorros Premium", productosAhorro.get(0).getNombreProducto());
//
//        assertEquals(1, productosCredito.size());
//        assertEquals("Tarjeta de Crédito Gold", productosCredito.get(0).getNombreProducto());
//    }
//
//    @Test
//    @DisplayName("Buscar por tipo inexistente debe retornar lista vacía")
//    void findByTipoProducto_ConTipoInexistente_DebeRetornarListaVacia() {
//        // Act
//        List<ProductoBancario> productos = repository.findByTipoProducto("TIPO_INEXISTENTE");
//
//        // Assert
//        assertNotNull(productos);
//        assertTrue(productos.isEmpty());
//    }
//
//    @Test
//    @DisplayName("Buscar por rango de tasa de interés debe retornar productos en rango")
//    void findByTasaInteresBetween_DebeRetornarProductosEnRango() {
//        // Act
//        List<ProductoBancario> productos = repository.findByTasaInteresBetween(
//            new BigDecimal("2.00"),
//            new BigDecimal("6.00")
//        );
//
//        // Assert
//        assertEquals(2, productos.size());
//        assertTrue(productos.stream().anyMatch(p -> p.getNombreProducto().equals("Cuenta de Ahorros Premium")));
//        assertTrue(productos.stream().anyMatch(p -> p.getNombreProducto().equals("CDT 6 meses")));
//    }
//
//    @Test
//    @DisplayName("Buscar por rango estrecho debe retornar solo productos que cumplan")
//    void findByTasaInteresBetween_ConRangoEstrecho_DebeRetornarFiltrado() {
//        // Act
//        List<ProductoBancario> productos = repository.findByTasaInteresBetween(
//            new BigDecimal("18.00"),
//            new BigDecimal("19.00")
//        );
//
//        // Assert
//        assertEquals(1, productos.size());
//        assertEquals("Tarjeta de Crédito Gold", productos.get(0).getNombreProducto());
//    }
//
//    @Test
//    @DisplayName("Buscar por nombre conteniendo texto debe ser case-insensitive")
//    void findByNombreProductoContainingIgnoreCase_DebeBuscarCaseInsensitive() {
//        // Act
//        List<ProductoBancario> conPremium = repository.findByNombreProductoContainingIgnoreCase("premium");
//        List<ProductoBancario> conPREMIUM = repository.findByNombreProductoContainingIgnoreCase("PREMIUM");
//        List<ProductoBancario> conCdt = repository.findByNombreProductoContainingIgnoreCase("cdt");
//
//        // Assert
//        assertEquals(1, conPremium.size());
//        assertEquals(1, conPREMIUM.size());
//        assertEquals(1, conCdt.size());
//
//        assertEquals("Cuenta de Ahorros Premium", conPremium.get(0).getNombreProducto());
//        assertEquals("CDT 6 meses", conCdt.get(0).getNombreProducto());
//    }
//
//    @Test
//    @DisplayName("Buscar por nombre con texto no existente debe retornar vacío")
//    void findByNombreProductoContainingIgnoreCase_ConTextoInexistente_DebeRetornarVacio() {
//        // Act
//        List<ProductoBancario> productos = repository.findByNombreProductoContainingIgnoreCase("INEXISTENTE");
//
//        // Assert
//        assertNotNull(productos);
//        assertTrue(productos.isEmpty());
//    }
//
//    @Test
//    @DisplayName("Buscar por tipo ordenado por tasa descendente debe estar ordenado correctamente")
//    void findByTipoProductoOrderByTasaInteresDesc_DebeEstarOrdenado() {
//        // Arrange - Crear otro producto de crédito con tasa diferente
//        ProductoBancario creditoPlatinum = new ProductoBancario();
//        creditoPlatinum.setNombreProducto("Tarjeta de Crédito Platinum");
//        creditoPlatinum.setDescripcion("Tarjeta premium");
//        creditoPlatinum.setTasaInteres(new BigDecimal("22.00"));
//        creditoPlatinum.setTipoProducto("CREDITO");
//        creditoPlatinum.setMontoMinimo(new BigDecimal("2000000.00"));
//        creditoPlatinum.setMontoMaximo(new BigDecimal("100000000.00"));
//        entityManager.persist(creditoPlatinum);
//        entityManager.flush();
//
//        // Act
//        List<ProductoBancario> productos = repository.findByTipoProductoOrderByTasaInteresDesc("CREDITO");
//
//        // Assert
//        assertEquals(2, productos.size());
//        assertTrue(productos.get(0).getTasaInteres().compareTo(productos.get(1).getTasaInteres()) > 0);
//        assertEquals("Tarjeta de Crédito Platinum", productos.get(0).getNombreProducto());
//        assertEquals("Tarjeta de Crédito Gold", productos.get(1).getNombreProducto());
//    }
//
//    @Test
//    @DisplayName("Verificar si existe por nombre debe retornar true para nombre existente")
//    void existsByNombreProducto_ConNombreExistente_DebeRetornarTrue() {
//        // Act
//        boolean existe = repository.existsByNombreProducto("Cuenta de Ahorros Premium");
//
//        // Assert
//        assertTrue(existe);
//    }
//
//    @Test
//    @DisplayName("Verificar si existe por nombre debe retornar false para nombre no existente")
//    void existsByNombreProducto_ConNombreNoExistente_DebeRetornarFalse() {
//        // Act
//        boolean existe = repository.existsByNombreProducto("Producto Inexistente");
//
//        // Assert
//        assertFalse(existe);
//    }
//
//    // =====================================================
//    // TESTS PARA VALIDACIONES Y EDGE CASES
//    // =====================================================
//
//    @Test
//    @DisplayName("Contar productos debe retornar número correcto")
//    void count_DebeRetornarNumeroCorrecto() {
//        // Act
//        long count = repository.count();
//
//        // Assert
//        assertEquals(3, count);
//    }
//
//    @Test
//    @DisplayName("Actualizar producto debe persistir cambios")
//    void update_DebePersistirCambios() {
//        // Arrange
//        ProductoBancario producto = repository.findById(productoAhorro.getId()).orElseThrow();
//        String nuevoNombre = "Cuenta de Ahorros Super Premium";
//        BigDecimal nuevaTasa = new BigDecimal("3.50");
//
//        // Act
//        producto.setNombreProducto(nuevoNombre);
//        producto.setTasaInteres(nuevaTasa);
//        repository.save(producto);
//        entityManager.flush();
//        entityManager.clear();
//
//        // Assert
//        ProductoBancario actualizado = repository.findById(producto.getId()).orElseThrow();
//        assertEquals(nuevoNombre, actualizado.getNombreProducto());
//        assertEquals(nuevaTasa, actualizado.getTasaInteres());
//    }
//
//    @Test
//    @DisplayName("Buscar productos con tasa exacta en el límite del rango")
//    void findByTasaInteresBetween_ConValoresEnLimites_DebeIncluirLimites() {
//        // Act - Buscar con límites exactos que coinciden con productos existentes
//        List<ProductoBancario> productos = repository.findByTasaInteresBetween(
//            new BigDecimal("2.75"),  // Límite inferior coincide con productoAhorro
//            new BigDecimal("5.25")   // Límite superior coincide con productoInversion
//        );
//
//        // Assert - Debe incluir ambos productos en los límites
//        assertEquals(2, productos.size());
//        assertTrue(productos.stream().anyMatch(p -> p.getTasaInteres().compareTo(new BigDecimal("2.75")) == 0));
//        assertTrue(productos.stream().anyMatch(p -> p.getTasaInteres().compareTo(new BigDecimal("5.25")) == 0));
//    }
//}
