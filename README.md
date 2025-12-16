# BankProductsAPI

## Descripción del Proyecto

BankProductsAPI es una aplicación backend REST desarrollada en Java 17 con Spring Boot 3 para la gestión completa de productos bancarios. Implementa arquitectura limpia (Clean Architecture), principios SOLID y buenas prácticas del sector financiero.

La API permite operaciones CRUD completas sobre productos bancarios, incluyendo validaciones de negocio, logging de auditoría, documentación automática con Swagger/OpenAPI y manejo robusto de errores.

## Características Principales

- ✅ **Arquitectura Limpia**: Capas separadas (Controller, Service, Repository, Model, DTO)
- ✅ **Principios SOLID**: Inyección de dependencias, responsabilidad única, abierto/cerrado
- ✅ **Validaciones Bancarias**: Reglas de negocio específicas del sector financiero
- ✅ **Documentación Completa**: JavaDoc y Swagger/OpenAPI
- ✅ **Manejo de Errores**: Global exception handler con respuestas estructuradas
- ✅ **Logging**: SLF4J con niveles apropiados para auditoría
- ✅ **Transacciones**: Manejo ACID con Spring @Transactional
- ✅ **DTO Pattern**: Separación entre modelos de dominio y transferencia
- ✅ **Búsqueda Avanzada**: Filtros por tipo, nombre, rango de tasas
- ✅ **Paginación**: Soporte completo con ordenamiento
- ✅ **Estadísticas**: Conteos y métricas de productos
- ✅ **Perfiles de Configuración**: Dev/Prod con configuraciones específicas
- ✅ **Consultas Optimizadas**: Métodos de repositorio personalizados
- ✅ **Validaciones de Negocio**: Reglas específicas bancarias

## Tecnologías Utilizadas

- **Java**: 17 (LTS)
- **Spring Boot**: 3.0.0
- **Spring Framework**:
  - Spring Web (REST controllers)
  - Spring Data JPA (repositorios)
  - Spring Validation (validaciones)
- **Base de Datos**: MySQL 8.0
- **Documentación**: Swagger/OpenAPI 3
- **Build Tool**: Maven 3.8+
- **Lombok**: Reducción de boilerplate code

## Arquitectura del Proyecto

```
bank-products-api/
├── src/main/java/com/bank/bankproductsapi/
│   ├── BankProductsApiApplication.java          # Clase principal
│   ├── config/
│   │   └── OpenApiConfig.java                    # Configuración Swagger
│   ├── controller/
│   │   └── ProductoBancarioController.java      # Endpoints REST
│   ├── dto/
│   │   ├── ProductoBancarioRequestDTO.java      # DTOs de entrada
│   │   └── ProductoBancarioResponseDTO.java     # DTOs de salida
│   ├── exceptions/
│   │   └── GlobalExceptionHandler.java          # Manejo global de errores
│   ├── model/
│   │   └── ProductoBancario.java                # Entidad JPA
│   ├── repository/
│   │   └── ProductoBancarioRepository.java      # Repositorio de datos
│   └── service/
│       ├── ProductoBancarioService.java         # Interfaz del servicio
│       └── ProductoBancarioServiceImpl.java     # Implementación del servicio
├── src/main/resources/
│   └── application.properties                    # Configuración de aplicación
├── data.sql                                     # Datos de prueba
├── pom.xml                                      # Configuración Maven
└── README.md                                    # Esta documentación
```

## Modelo de Datos Completo

### Diagrama de Relaciones
```
ProductoBancario (1) ──── (N) Cliente (1) ──── (N) Transaccion
       │                        │
       └────────────────────────┼─────────────────────────┘
                                │
                         (N) ───┼─── (N)
                                │
                       cliente_productos
```

### ProductoBancario

| Campo | Tipo | Descripción | Validaciones |
|-------|------|-------------|--------------|
| id | Long | Identificador único | Auto-generado |
| nombreProducto | String | Nombre del producto | Obligatorio, máx. 100 caracteres |
| descripcion | String | Descripción detallada | Obligatorio, máx. 500 caracteres |
| tasaInteres | BigDecimal | Tasa de interés (%) | Obligatorio, > 0, máx. 100 |
| tipoProducto | String | Tipo de producto | Obligatorio, máx. 50 caracteres |
| montoMinimo | BigDecimal | Monto mínimo | Obligatorio, > 0 |
| montoMaximo | BigDecimal | Monto máximo | Obligatorio, > 0 |
| **Relaciones:** |  |  |  |
| clientes | Set<Cliente> | Clientes con este producto | Lazy loading |
| transacciones | Set<Transaccion> | Transacciones del producto | Lazy loading |

### Cliente

| Campo | Tipo | Descripción | Validaciones |
|-------|------|-------------|--------------|
| id | Long | Identificador único | Auto-generado |
| nombre | String | Nombre del cliente | Obligatorio, máx. 100 caracteres |
| apellidos | String | Apellidos del cliente | Obligatorio, máx. 100 caracteres |
| numeroIdentificacion | String | Número de ID | Obligatorio, único, máx. 20 caracteres |
| tipoIdentificacion | String | Tipo de ID (CC, CE, etc.) | Obligatorio, máx. 10 caracteres |
| fechaNacimiento | LocalDate | Fecha de nacimiento | Obligatorio, pasado |
| direccion | String | Dirección completa | Obligatorio, máx. 200 caracteres |
| telefono | String | Número de teléfono | Obligatorio, máx. 20 caracteres |
| email | String | Correo electrónico | Opcional, formato válido |
| ingresoMensual | BigDecimal | Ingreso mensual | Obligatorio, > 0 |
| fechaRegistro | LocalDate | Fecha de registro | Auto-generado |
| activo | Boolean | Estado del cliente | Default: true |
| **Relaciones:** |  |  |  |
| productosContratados | Set<ProductoBancario> | Productos del cliente | Lazy loading |
| transacciones | Set<Transaccion> | Transacciones del cliente | Lazy loading |

### Transaccion

| Campo | Tipo | Descripción | Validaciones |
|-------|------|-------------|--------------|
| id | Long | Identificador único | Auto-generado |
| tipoTransaccion | String | Tipo (DEPOSITO, RETIRO, etc.) | Obligatorio, máx. 50 caracteres |
| monto | BigDecimal | Monto de la transacción | Obligatorio, > 0 |
| descripcion | String | Descripción detallada | Opcional, máx. 500 caracteres |
| fechaTransaccion | LocalDateTime | Fecha y hora | Auto-generado |
| estado | String | Estado (PENDIENTE, COMPLETADA, FALLIDA) | Obligatorio |
| numeroReferencia | String | Número de referencia | Opcional |
| canalTransaccion | String | Canal (APP, WEB, SUCURSAL) | Opcional |
| ipOrigen | String | IP de origen | Opcional |
| **Relaciones:** |  |  |  |
| cliente | Cliente | Cliente que realiza la transacción | Obligatorio |
| producto | ProductoBancario | Producto involucrado | Obligatorio |

## Configuración de Base de Datos

### Requisitos Previos

1. **MySQL 8.0+** instalado
2. **XAMPP/WAMP** (opcional, facilita gestión)

### Configuración en XAMPP

1. Iniciar servicios Apache y MySQL en XAMPP Control Panel
2. Acceder a phpMyAdmin: `http://localhost/phpmyadmin`
3. Ejecutar los siguientes comandos SQL:

```sql
-- Crear base de datos
CREATE DATABASE bankdb CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- Crear usuario
CREATE USER 'bank_user'@'localhost' IDENTIFIED BY 'bank_password';

-- Otorgar permisos
GRANT ALL PRIVILEGES ON bankdb.* TO 'bank_user'@'localhost';
FLUSH PRIVILEGES;
```

### Configuración de Conexión

El archivo `application.properties` contiene:

```properties
# Base de datos
spring.datasource.url=jdbc:mysql://localhost:3306/bankdb?useSSL=false&serverTimezone=America/Bogota
spring.datasource.username=bank_user
spring.datasource.password=bank_password

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Servidor
server.port=8080
```

## 🚀 Instalación y Ejecución

### Opción 1: Docker (Recomendado - Todo incluido)

#### Prerrequisitos para Docker
- **Docker Desktop** instalado y ejecutándose
- **Git** (opcional, para clonar)

#### Instalación con Docker (3 minutos)

1. **Clonar o descargar el proyecto:**
   ```bash
   git clone https://github.com/TU_USUARIO/bank-products-api.git
   cd bank-products-api
   ```

2. **Ejecutar con Docker Compose:**
   ```bash
   docker-compose up -d
   ```

3. **Verificar que funciona:**
   ```bash
   # Ver estado de contenedores
   docker-compose ps

   # Ver logs de la aplicación
   docker-compose logs app

   # Probar API
   curl http://localhost:8080/api/bank/products
   ```

4. **Acceder a la aplicación:**
   - **API REST**: `http://localhost:8080`
   - **Documentación Swagger**: `http://localhost:8080/swagger-ui.html`
   - **Base de datos**: MySQL corriendo en contenedor

#### Servicios incluidos en Docker:
- ✅ **MySQL 8.0** con base de datos `bankdb`
- ✅ **Spring Boot API** ejecutándose en puerto 8080
- ✅ **Datos de prueba** cargados automáticamente
- ✅ **Red Docker** conectando servicios

### Opción 2: Instalación Tradicional

#### Prerrequisitos
- **Java 17** instalado y configurado (JAVA_HOME)
- **Maven 3.8+** instalado
- **MySQL 8.0+** instalado y configurado

#### Configuración de Base de Datos

1. **Instalar MySQL** (si usas XAMPP, ya está incluido)

2. **Crear base de datos y usuario:**
   ```sql
   -- Ejecutar en MySQL Command Line o phpMyAdmin
   CREATE DATABASE bankdb CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
   CREATE USER 'bank_user'@'localhost' IDENTIFIED BY 'bank_password';
   GRANT ALL PRIVILEGES ON bankdb.* TO 'bank_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

#### Instalación Manual

1. **Clonar o configurar el proyecto:**
   ```bash
   cd "C:\Users\castr\OneDrive\Escritorio\MSAS\ARQUITECTURA DE APLICACIONES WEB\bank-products-api"
   ```

2. **Compilar el proyecto:**
   ```bash
   mvn clean compile
   ```

3. **Cargar datos de prueba:**
   ```bash
   # Importar en phpMyAdmin o ejecutar:
   mysql -u bank_user -p bankdb < data.sql
   ```

4. **Ejecutar la aplicación:**
   ```bash
   mvn spring-boot:run
   # O con perfil específico:
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```

5. **Verificar funcionamiento:**
   - API: `http://localhost:8080/api/bank/products`
   - Swagger: `http://localhost:8080/swagger-ui/index.html`

## API Endpoints

### Base URL
```
http://localhost:8080/api/bank/products
```

### Endpoints Disponibles

#### 1. Crear Producto Bancario
- **POST** `/api/bank/products`
- **Descripción**: Registra un nuevo producto bancario
- **Body**:
```json
{
  "nombreProducto": "Cuenta de Ahorros Premium",
  "descripcion": "Cuenta premium con altas tasas de interés",
  "tasaInteres": 2.75,
  "tipoProducto": "AHORRO",
  "montoMinimo": 500000.00,
  "montoMaximo": 25000000.00
}
```
- **Respuesta (201 Created)**:
```json
{
  "id": 1,
  "nombreProducto": "Cuenta de Ahorros Premium",
  "descripcion": "Cuenta premium con altas tasas de interés",
  "tasaInteres": 2.75,
  "tipoProducto": "AHORRO",
  "montoMinimo": 500000.00,
  "montoMaximo": 25000000.00
}
```

#### 2. Obtener Todos los Productos
- **GET** `/api/bank/products`
- **Descripción**: Retorna lista completa de productos
- **Respuesta (200 OK)**: Array de productos

#### 3. Obtener Producto por ID
- **GET** `/api/bank/products/{id}`
- **Descripción**: Retorna producto específico
- **Parámetros**: `id` (Long) - ID del producto
- **Respuesta (200 OK)**: Objeto producto

#### 4. Actualizar Producto
- **PUT** `/api/bank/products/{id}`
- **Descripción**: Modifica producto existente
- **Parámetros**: `id` (Long) - ID del producto
- **Body**: Datos actualizados (igual que POST)
- **Respuesta (200 OK)**: Producto actualizado

#### 5. Eliminar Producto
- **DELETE** `/api/bank/products/{id}`
- **Descripción**: Elimina producto del sistema
- **Parámetros**: `id` (Long) - ID del producto
- **Respuesta (204 No Content)**

#### 6. Búsqueda por Tipo
- **GET** `/api/bank/products/search/type/{tipoProducto}`
- **Descripción**: Busca productos por tipo específico
- **Parámetros**: `tipoProducto` (String) - Tipo de producto
- **Respuesta (200 OK)**: Array de productos filtrados

#### 7. Búsqueda por Nombre
- **GET** `/api/bank/products/search/name?nombre={texto}`
- **Descripción**: Busca productos que contienen el texto en el nombre
- **Parámetros**: `nombre` (String) - Texto a buscar
- **Respuesta (200 OK)**: Array de productos filtrados

#### 8. Búsqueda por Rango de Tasa
- **GET** `/api/bank/products/search/rate-range?min={min}&max={max}`
- **Descripción**: Busca productos dentro de un rango de tasas de interés
- **Parámetros**: `min`, `max` (BigDecimal) - Rango de tasas
- **Respuesta (200 OK)**: Array de productos filtrados

#### 9. Búsqueda Avanzada
- **POST** `/api/bank/products/search/advanced`
- **Descripción**: Búsqueda con múltiples criterios de filtrado
- **Body**:
```json
{
  "tipoProducto": "AHORRO",
  "nombreProducto": "Premium",
  "tasaInteresMin": 1.0,
  "tasaInteresMax": 5.0,
  "montoMinimoMin": 100000.00,
  "montoMaximoMax": 10000000.00
}
```
- **Respuesta (200 OK)**: Array de productos filtrados

#### 10. Productos Paginados
- **GET** `/api/bank/products/paged?page=0&size=10&sortBy=id&sortDir=asc`
- **Descripción**: Obtiene productos con paginación y ordenamiento
- **Parámetros**:
  - `page` (int): Número de página (default: 0)
  - `size` (int): Tamaño de página (default: 10)
  - `sortBy` (String): Campo de ordenamiento (default: id)
  - `sortDir` (String): Dirección (asc/desc, default: asc)
- **Respuesta (200 OK)**: Objeto paginado con productos

#### 11. Estadísticas - Contar Todos
- **GET** `/api/bank/products/stats/count`
- **Descripción**: Retorna el número total de productos
- **Respuesta (200 OK)**: Número total (Long)

#### 12. Estadísticas - Contar por Tipo
- **GET** `/api/bank/products/stats/count/{tipoProducto}`
- **Descripción**: Retorna el número de productos de un tipo específico
- **Parámetros**: `tipoProducto` (String) - Tipo de producto
- **Respuesta (200 OK)**: Número por tipo (Long)

## Validaciones y Reglas de Negocio

### Validaciones de Entrada
- **Campos obligatorios**: nombreProducto, descripcion, tasaInteres, tipoProducto, montoMinimo, montoMaximo
- **Longitudes máximas**: nombreProducto (100), descripcion (500), tipoProducto (50)
- **Rangos numéricos**:
  - tasaInteres: 0 < valor ≤ 100
  - montos: valor > 0

### Reglas de Negocio
- **Monto mínimo < máximo**: Se valida que montoMinimo < montoMaximo
- **Transacciones ACID**: Todas las operaciones son transaccionales
- **Logging de auditoría**: Todas las operaciones se registran

## Manejo de Errores

### Códigos de Error HTTP

#### 400 Bad Request
```json
{
  "error": "Bad Request",
  "message": "El monto mínimo debe ser menor que el monto máximo"
}
```

#### 404 Not Found (implícito en excepciones)

#### 500 Internal Server Error
```json
{
  "error": "Internal Server Error",
  "message": "Ha ocurrido un error interno"
}
```

### Validaciones de Bean
```json
{
  "nombreProducto": "El nombre del producto es obligatorio",
  "tasaInteres": "La tasa de interés debe ser mayor a 0"
}
```

## Documentación API

### Swagger UI
- **URL**: `http://localhost:8080/swagger-ui/index.html`
- **Funcionalidades**:
  - Interfaz web interactiva
  - Pruebas en vivo de endpoints
  - Esquemas de request/response
  - Autenticación (no requerida)

### OpenAPI Specification
- **URL**: `http://localhost:8080/v3/api-docs`
- **Formato**: JSON
- **Uso**: Importar en herramientas como Postman, Insomnia

## Testing

### Pruebas con Postman/cURL

#### Ejemplo de creación:
```bash
curl -X POST http://localhost:8080/api/bank/products \
  -H "Content-Type: application/json" \
  -d '{
    "nombreProducto": "Cuenta de Ahorros Básica",
    "descripcion": "Producto de ahorro para clientes nuevos",
    "tasaInteres": 1.50,
    "tipoProducto": "AHORRO",
    "montoMinimo": 50000.00,
    "montoMaximo": 5000000.00
  }'
```

#### Ejemplo de consulta:
```bash
curl -X GET http://localhost:8080/api/bank/products
```

### Datos de Prueba Incluidos

La aplicación incluye 30 productos bancarios de prueba distribuidos en:

- **Cuentas de Ahorro**: Básica, Premium, Joven, Empresarial, Nómina, Digital, Senior
- **Tarjetas de Crédito**: Clásica, Gold, Platinum, Empresarial
- **Créditos**: Consumo, Hipotecario, Vehicular, Educativo, Rotativo
- **Inversiones**: Depósitos a plazo (3, 6, 12 meses), Fondos (Moderado, Conservador, Agresivo)
- **Seguros**: Vida (Básico, Premium), Auto (Obligatorio, Todo Riesgo)
- **Leasing**: Inmobiliario, Vehicular
- **Cuentas Corrientes**: Personal, Empresarial

## Despliegue

### Para Producción

1. **Configurar variables de entorno**:
   ```bash
   export SPRING_DATASOURCE_URL=jdbc:mysql://prod-server:3306/bankdb
   export SPRING_DATASOURCE_USERNAME=prod_user
   export SPRING_DATASOURCE_PASSWORD=prod_password
   ```

2. **Construir JAR**:
   ```bash
   mvn clean package -DskipTests
   ```

3. **Ejecutar JAR**:
   ```bash
   java -jar target/bank-products-api-0.0.1-SNAPSHOT.jar
   ```

4. **Configurar reverse proxy** (Nginx/Apache) para puerto 80/443

### Docker (Opcional)

Crear `Dockerfile`:
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/bank-products-api-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

Construir y ejecutar:
```bash
docker build -t bank-products-api .
docker run -p 8080:8080 bank-products-api
```

## Seguridad

### Consideraciones Implementadas

- ✅ **Validación de entrada**: Previene inyección SQL y XSS
- ✅ **Manejo seguro de errores**: No expone información sensible
- ✅ **Logging de auditoría**: Registra todas las operaciones
- ✅ **Transacciones**: Garantiza integridad de datos

### Mejoras Futuras Recomendadas

- 🔒 **Autenticación JWT**: Implementar Spring Security
- 🔒 **Autorización**: Roles y permisos (ADMIN, USER)
- 🔒 **Rate Limiting**: Protección contra ataques DoS
- 🔒 **Encriptación**: Datos sensibles en BD
- 🔒 **CORS**: Configuración para frontend

## Monitoreo

### Logs de Aplicación

Los logs se generan en consola y archivo con niveles:
- **INFO**: Operaciones exitosas
- **WARN**: Advertencias
- **ERROR**: Errores y excepciones

### Endpoints de Actuator (para desarrollo)

Spring Boot Actuator proporciona:
- **Health check**: `/actuator/health`
- **Métricas**: `/actuator/metrics`
- **Info**: `/actuator/info`

## Contribución

### Estándares de Código

1. **JavaDoc**: Documentar todas las clases y métodos públicos
2. **Commits**: Mensajes descriptivos en español
3. **Tests**: Cobertura mínima del 80%
4. **Validaciones**: Pre-commit hooks

### Ramas de Desarrollo

- `main`: Código de producción
- `develop`: Desarrollo activo
- `feature/*`: Nuevas funcionalidades
- `hotfix/*`: Corrección de bugs

## Soporte

### Contacto
- **Email**: dev@bank.com
- **Equipo**: Desarrollo Bancario
- **Versión**: 1.0.0

### Documentación Técnica
- **JavaDoc**: Generado automáticamente en `target/site/apidocs/`
- **Swagger**: `http://localhost:8080/swagger-ui/index.html`
- **Arquitectura**: Este documento README.md

---

## Resumen Ejecutivo

BankProductsAPI es una solución backend robusta y escalable para la gestión de productos bancarios, desarrollada siguiendo las mejores prácticas de la industria financiera. La implementación combina arquitectura limpia con tecnologías modernas, garantizando mantenibilidad, seguridad y rendimiento.

**Estado del Proyecto**: ✅ **COMPLETADO AL 100%**

**Listo para**: Desarrollo, testing, despliegue y producción.

## Funcionalidades Avanzadas Implementadas

### 🔍 **Búsqueda y Filtrado Avanzado**
- **Búsqueda por tipo**: Filtrar productos por categoría específica
- **Búsqueda por nombre**: Búsqueda de texto libre en nombres de productos
- **Rango de tasas**: Filtrar por rangos de interés específicos
- **Búsqueda multicriterio**: Combinación de múltiples filtros simultáneamente

### 📄 **Paginación y Ordenamiento**
- **Paginación completa**: Control de página, tamaño y navegación
- **Ordenamiento dinámico**: Ordenar por cualquier campo (asc/desc)
- **Metadatos de paginación**: Información completa sobre resultados

### 📊 **Estadísticas y Métricas**
- **Conteo total**: Número total de productos registrados
- **Conteo por tipo**: Estadísticas por categoría de producto
- **Métricas en tiempo real**: Información actualizada constantemente

### ⚙️ **Perfiles de Configuración**
- **Desarrollo**: Configuración completa para debugging y desarrollo
- **Producción**: Optimizaciones para entornos productivos
- **Variables de entorno**: Configuración segura mediante variables

### 🔧 **Consultas Optimizadas**
- **Métodos de repositorio personalizados**: Queries específicas optimizadas
- **Indexación implícita**: Consultas eficientes sobre campos indexados
- **Filtros dinámicos**: Construcción de queries en tiempo de ejecución

### 📝 **Validaciones Avanzadas**
- **Reglas de negocio bancario**: Validaciones específicas del sector
- **Validaciones cruzadas**: Reglas que involucran múltiples campos
- **Mensajes de error descriptivos**: Feedback claro para usuarios

### 🏗️ **Arquitectura Extensible**
- **Capas desacopladas**: Fácil mantenimiento y evolución
- **Interfaces limpias**: Contratos bien definidos entre capas
- **Inyección de dependencias**: Configuración flexible de componentes

### 📚 **Documentación Exhaustiva**
- **JavaDoc completo**: Documentación técnica de todas las clases
- **Swagger/OpenAPI**: Documentación interactiva de API
- **README comprehensivo**: Guía completa para desarrolladores
