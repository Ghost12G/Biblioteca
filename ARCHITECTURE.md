# Documentación de Arquitectura - ms-biblioteca

## 🏗️ Patrón de Arquitectura

La aplicación sigue el patrón **MVC Multicapas** (Model-View-Controller) adaptado a arquitectura de microservicios. La separación de responsabilidades es clara y permite escalabilidad, mantenibilidad y testing.

```
┌─────────────────────────────────────────────────────────┐
│                   Cliente HTTP / Angular                 │
└──────────────────────┬──────────────────────────────────┘
                       │ REST API
                       ▼
┌─────────────────────────────────────────────────────────┐
│                   Controller Layer                       │
│  - AuthController                                       │
│  - LibroController                                      │
│  - UsuarioController                                    │
│  - PrestamoController                                   │
└──────────────────────┬──────────────────────────────────┘
                       │
        ┌──────────────┴──────────────┐
        ▼                             ▼
┌───────────────────┐      ┌──────────────────┐
│ Exception Handler │      │  JWT Filter      │
│ (GlobalException) │      │  (JwtAuthFilter) │
└───────────────────┘      └──────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────┐
│                   Service Layer                         │
│  - AuthService / AuthServiceImpl                        │
│  - LibroService / LibroServiceImpl                      │
│  - UsuarioService / UsuarioServiceImpl                  │
│  - PrestamoService / PrestamoServiceImpl                │
└──────────────────────┬──────────────────────────────────┘
                       │
        ┌──────────────┴──────────────┐
        ▼                             ▼
┌───────────────────────┐    ┌──────────────────────┐
│    Mapper Layer       │    │  DTO Layer           │
│  - UsuarioMapper      │    │  - LoginRequest      │
│  - LibroMapper        │    │  - CrearLibroRequest │
│  - PrestamoMapper     │    │  - LibroResponse     │
└───────────────────────┘    │  - PrestamoResponse  │
                             └──────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────┐
│                Repository Layer                         │
│  - RolRepository                                        │
│  - UsuarioRepository                                    │
│  - LibroRepository                                      │
│  - PrestamoRepository                                   │
└──────────────────────┬──────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────┐
│                   Entity Layer                          │
│  - Rol                                                  │
│  - Usuario                                              │
│  - Libro                                                │
│  - Prestamo                                             │
└──────────────────────┬──────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────┐
│              PostgreSQL Database                        │
│  - tm_rol                                               │
│  - tm_usuario                                           │
│  - tm_libro                                             │
│  - tm_prestamo                                          │
└─────────────────────────────────────────────────────────┘
```

## 📦 Componentes Principales

### 1. **Controller Layer** (Controladores REST)
**Responsabilidad**: Recibir solicitudes HTTP, validar entrada, invocar servicios y retornar respuestas.

- `AuthController`: Maneja autenticación y registro
- `LibroController`: Gestiona operaciones CRUD de libros
- `UsuarioController`: Obtiene información de usuarios
- `PrestamoController`: Gestiona préstamos y devoluciones

**Características**:
- Validación de entrada con `@Valid`
- Respuestas estandarizadas con `ApiResponse`
- Documentación con anotaciones Swagger
- Control de acceso con `@PreAuthorize`

### 2. **Service Layer** (Lógica de Negocio)
**Responsabilidad**: Implementar la lógica de negocio, validaciones complejas y orquestación.

- `AuthService`: Autenticación y registro de usuarios
- `LibroService`: CRUD y consultas de libros
- `UsuarioService`: Gestión de usuarios
- `PrestamoService`: Lógica de préstamos y cálculo de multas

**Características**:
- Transacciones (`@Transactional`)
- Validaciones de negocio
- Operaciones atómicas
- Manejo de eventos
- Logging detallado

### 3. **Repository Layer** (Acceso a Datos)
**Responsabilidad**: Abstraer la capa de acceso a datos usando Spring Data JPA.

- `RolRepository`: Consultas sobre roles
- `UsuarioRepository`: Búsquedas de usuarios por username, email, etc.
- `LibroRepository`: Búsquedas complejas de libros disponibles
- `PrestamoRepository`: Consultas sobre préstamos activos, retrasados, etc.

**Características**:
- Queries personalizadas con `@Query`
- Métodos finder automáticos
- Paginación y sorting
- Consultas optimizadas

### 4. **Entity Layer** (Modelo de Datos)
**Responsabilidad**: Definir las entidades persistentes con sus relaciones.

```
Rol (1) ─────→ (N) Usuario
               ├─────→ (N) Préstamo ─────→ (N) Libro
               
Libro (1) ─────→ (N) Préstamo
```

**Características**:
- Anotaciones JPA (`@Entity`, `@Table`, `@Column`)
- Ciclos de vida (`@PrePersist`, `@PreUpdate`)
- Relaciones mappedBy
- Generación automática de secuencias

### 5. **Mapper Layer** (Conversión de Datos)
**Responsabilidad**: Convertir entre Entidades y DTOs usando MapStruct.

- Mapping automático sin boilerplate
- Type-safe conversions
- Configuraciones personalizadas

### 6. **Security Layer** (Seguridad)
**Responsabilidad**: Implementar autenticación y autorización.

- `JwtUtil`: Generación y validación de JWT
- `JwtAuthFilter`: Filtro que extrae y valida tokens
- `CustomUserDetailsService`: Carga detalles de usuario
- `SecurityConfig`: Configuración de Spring Security

**Características**:
- JWT con RS512
- Control de acceso por roles
- Filtros personalizados
- Manejo de excepciones de seguridad

### 7. **Config Layer** (Configuración)
**Responsabilidad**: Configurar componentes de la aplicación.

- `SecurityConfig`: Configuración de seguridad
- `SwaggerConfig`: Documentación OpenAPI

### 8. **Exception Layer** (Manejo de Excepciones)
**Responsabilidad**: Centralizar el manejo de excepciones.

- `ResourceNotFoundException`: Recurso no encontrado (404)
- `ResourceConflictException`: Conflicto de datos (409)
- `GlobalException`: Manejador global de excepciones

## 🔌 Flujo de una Solicitud

### Ejemplo: Crear Préstamo

```
1. Cliente HTTP
   ↓ POST /api/v1/prestamos + JWT Token
2. PrestamoController.crearPrestamo()
   ↓ Valida DTO con @Valid
3. JwtAuthFilter
   ↓ Extrae y valida Token
4. SecurityConfig
   ↓ Verifica rol ADMIN con @PreAuthorize
5. PrestamoServiceImpl.crearPrestamo()
   ↓ Obtiene Usuario y Libro del repositorio
   ↓ Valida reglas de negocio (copias disponibles)
   ↓ Crea Prestamo y decrementa copias disponibles
6. PrestamoRepository.save()
   ↓ Persiste en base de datos con Hibernate
7. PrestamoMapper.toResponse()
   ↓ Convierte a PrestamoResponse
8. ApiResponse wrapper
   ↓ Retorna respuesta JSON
9. Cliente HTTP
   ↓ 201 CREATED + Préstamo creado
```

## 🧵 Patrón de Transacciones

Las operaciones críticas están protegidas con transacciones:

```java
@Service
@Transactional  // ← Abre transacción
public class PrestamoServiceImpl {
    
    @Override
    public PrestamoResponse crearPrestamo(CrearPrestamoRequest request) {
        // 1. Obtener datos
        Usuario usuario = usuarioRepository.findById(...)
        Libro libro = libroRepository.findById(...)
        
        // 2. Crear prestamo
        Prestamo prestamo = Prestamo.builder()...
        prestamoRepository.save(prestamo)  // ← INSERT
        
        // 3. Actualizar copias
        libro.setCopiasDisponibles(...)
        libroRepository.save(libro)  // ← UPDATE
        
        // 3. Si hay excepción → ROLLBACK automático
        // 4. Si todo OK → COMMIT automático
    }
}
```

## 🔐 Flujo de Seguridad

```
1. Login Request
   ↓ AuthController.login()
   ↓ AuthenticationManager.authenticate()
   ↓ CustomUserDetailsService.loadUserByUsername()
   ↓ Comparar contraseña con BCrypt
   
2. Token Generated
   ↓ JwtUtil.generateToken()
   ↓ Firmar con clave secreta HS512
   ↓ Retornar Bearer Token
   
3. Solicitud Protegida
   ↓ Client envía: Authorization: Bearer {token}
   ↓ JwtAuthFilter extrae token
   ↓ JwtUtil valida token
   ↓ CustomUserDetailsService carga usuario
   ↓ SecurityContext.setAuthentication()
   
4. En el controlador
   ↓ @PreAuthorize("hasRole('ADMIN')")
   ↓ Spring Security comprueba roles
   ↓ Permite o deniega acceso
```

## 📊 Patrones de Diseño Utilizados

### 1. **DTO Pattern**
Separar representación externa de datos internos para seguridad y flexibilidad.

```java
@Entity
public class Usuario { ... }

@Getter @Setter
public class UsuarioResponse { ... }
```

### 2. **Mapper Pattern** (MapStruct)
Conversión automática entre objeto de presentación y persistencia.

```java
@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioResponse toResponse(Usuario usuario);
}
```

### 3. **Repository Pattern**
Abstraer la capa de persistencia.

```java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}
```

### 4. **Service Locator**
Acceder a servicios sin acoplamiento directo (inyección de dependencias).

```java
@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UsuarioRepository usuarioRepository;
}
```

### 5. **Exception Handler Pattern**
Centralizar manejo de excepciones.

```java
@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> manejar(...) { ... }
}
```

### 6. **Strategy Pattern** (JWT)
Diferentes estrategias de seguridad intercambiables.

```java
public interface PasswordEncoder { ... }  // Abstraerlo
BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
```

## 🧪 Testing Strategy

### Unit Tests
- Probar servicios en aislamiento
- Mock de repositorios
- Test de validaciones de negocio

### Integration Tests
- Test de bases de datos
- Test de transacciones
- Test de seguridad

### E2E Tests
- Usar Postman/REST Assured
- Probar flujos completos
- Validar respuestas HTTP

## 📈 Escalabilidad y Performance

### Optimizaciones implementadas:
1. **Lazy Loading**: Relaciones `fetch = FetchType.LAZY`
2. **Query Optimization**: Queries personalizadas con `@Query`
3. **Connection Pooling**: HikariCP con 10 conexiones máximo
4. **Caching**: Posibilidad de añadir Redis
5. **Pagination**: Preparado para paginar resultados grandes

### Futuras mejoras:
- Implementar Redis para cacheo
- Dockerizar la aplicación
- Configurar logs centralizados
- Metrics con Micrometer/Prometheus
- Load balancing con Nginx

## 🚀 Deployment

### Local Development
```bash
mvn spring-boot:run
```

### Production Build
```bash
mvn clean package
java -jar target/ms-biblioteca-0.0.1-SNAPSHOT.jar
```

### Docker (futuro)
```dockerfile
FROM openjdk:21-jdk
COPY target/ms-biblioteca.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## 📚 Recursos del Proyecto

- **Configuración**: `application.yaml`
- **Seguridad**: `SecurityConfig.java`
- **DTOs**: `dto/` carpeta
- **Entidades**: `entity/` carpeta
- **Servicios**: `service/impl/` carpeta
- **API Docs**: http://localhost:8080/swagger-ui.html

---

**Arquitectura diseñada para ser escalable, mantenible y seguir mejores prácticas de OOP y SOLID.**
