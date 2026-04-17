# API de Gestión de Biblioteca Universitaria - ms-biblioteca

## 📚 Descripción del Proyecto

**ms-biblioteca** es una API RESTful desarrollada en **Java 21** con **Spring Boot 3.5.7** que proporciona una solución integral para la gestión de bibliotecas universitarias. La aplicación permite administrar el catálogo de libros, usuarios, préstamos y devoluciones con seguridad mediante **JWT (JSON Web Tokens)** y control de acceso basado en roles.

## 🎯 Características Principales

✅ **Autenticación segura con JWT** - Tokens sin estado para mayor eficiencia  
✅ **Control de acceso por roles** - ADMIN (gestión total) y USUARIO (consultas)  
✅ **Gestión completa de libros** - CRUD con búsqueda por título, autor y disponibilidad  
✅ **Sistema de préstamos y devoluciones** - Cálculo automático de multas por retraso  
✅ **Validaciones complejas** - DTOs con validaciones en cascade  
✅ **Base de datos relacional** - PostgreSQL con JPA y Hibernate  
✅ **Documentación interactiva** - Swagger/OpenAPI 3.0 integrado  
✅ **Manejo centralizado de excepciones** - Respuestas consistentes  

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|----------|
| Java | 21 | Lenguaje principal |
| Spring Boot | 3.5.7 | Framework web |
| Spring Security | 6.x | Autenticación y autorización |
| JWT (JJWT) | 0.12.3 | Generación y validación de tokens |
| Spring Data JPA | 3.5.7 | Acceso a datos |
| Hibernate | 6.x | ORM |
| PostgreSQL | 12+ | Base de datos relacional |
| MapStruct | 1.6.3 | Mapper de entidades |
| SpringDoc OpenAPI | 2.3.0 | Documentación Swagger |
| Lombok | 1.18.x | Reducción de código boilerplate |
| Maven | 3.8+ | Gestor de dependencias |

## 📋 Prerrequisitos

- **Java 21** instalado y configurado en PATH
- **PostgreSQL 12+** instalado y ejecutándose
- **Maven 3.8+** instalado
- **Git** para clonar el repositorio

## 📁 Estructura del Proyecto

```
ms-biblioteca/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── pe/edu/idat/gestion/app/ms/biblioteca/
│   │   │       ├── config/              # Configuraciones (Security, Swagger)
│   │   │       ├── controller/          # Controladores REST
│   │   │       ├── dto/                 # Data Transfer Objects
│   │   │       ├── entity/              # Entidades JPA
│   │   │       ├── exception/           # Excepciones personalizadas
│   │   │       ├── mapper/              # Mappers (MapStruct)
│   │   │       ├── repository/          # Repositorios Spring Data
│   │   │       ├── security/            # Componentes de seguridad
│   │   │       ├── service/             # Lógica de negocio
│   │   │       └── MsBibliotecaApplication.java
│   │   └── resources/
│   │       ├── application.yaml         # Configuración principal
│   │       └── static/
│   └── test/
│       └── java/                        # Pruebas unitarias
├── pom.xml                              # Configuración Maven
└── README.md                            # Este archivo
```

## 🗄️ Modelo de Base de Datos

### Entidades principales:

#### **tm_rol** (Roles)
```sql
- niid_rol: SERIAL PRIMARY KEY
- snom_rol: VARCHAR(50) UNIQUE NOT NULL
- sdescripcion: VARCHAR(255)
- nestado: INTEGER DEFAULT 1
```

#### **tm_usuario** (Usuarios)
```sql
- niid_usuario: SERIAL PRIMARY KEY
- snombre: VARCHAR(100) NOT NULL
- sapellido: VARCHAR(100) NOT NULL
- semail: VARCHAR(100) UNIQUE NOT NULL
- susername: VARCHAR(50) UNIQUE NOT NULL
- spassword: VARCHAR(255) NOT NULL
- scodigo_estudiante: VARCHAR(50) UNIQUE
- niid_rol: FOREIGN KEY (tm_rol)
- nestado: INTEGER DEFAULT 1
- dfecha_creacion: TIMESTAMP DEFAULT NOW()
- dfecha_actualizacion: TIMESTAMP
```

#### **tm_libro** (Libros)
```sql
- niid_libro: SERIAL PRIMARY KEY
- stitle: VARCHAR(200) NOT NULL
- sautor: VARCHAR(150) NOT NULL
- sisbn: VARCHAR(20) UNIQUE NOT NULL
- sdescripcion: VARCHAR(500)
- seditorial: VARCHAR(100)
- nano_publicacion: INTEGER
- sgenero: VARCHAR(50)
- ncopias_disponibles: INTEGER DEFAULT copias_totales
- ncopias_totales: INTEGER NOT NULL
- nestado: INTEGER DEFAULT 1
- dfecha_creacion: TIMESTAMP DEFAULT NOW()
- dfecha_actualizacion: TIMESTAMP
```

#### **tm_prestamo** (Préstamos)
```sql
- niid_prestamo: SERIAL PRIMARY KEY
- niid_usuario: FOREIGN KEY (tm_usuario)
- niid_libro: FOREIGN KEY (tm_libro)
- dfecha_prestamo: DATE NOT NULL
- dfecha_devolucion_esperada: DATE NOT NULL
- dfecha_devolucion_real: DATE
- sestado_prestamo: VARCHAR(20) DEFAULT 'ACTIVO'
- snota_multa: VARCHAR(500)
- nestado: INTEGER DEFAULT 1
- dfecha_creacion: TIMESTAMP DEFAULT NOW()
- dfecha_actualizacion: TIMESTAMP
```

### Relaciones:
- **1:N** - Rol → Usuario
- **1:N** - Usuario → Préstamo
- **1:N** - Libro → Préstamo

## 🚀 Instalación y Configuración

### 1. Clonar el repositorio
```bash
git clone https://github.com/tu-usuario/ms-biblioteca.git
cd ms-biblioteca
```

### 2. Configurar PostgreSQL

```bash
# Conectarse a PostgreSQL
psql -U postgres

# Crear usuario para la aplicación
CREATE USER postgres WITH PASSWORD 'postgres';

# Crear base de datos
CREATE DATABASE bd_biblioteca;

# Asignar permisos
GRANT ALL PRIVILEGES ON DATABASE bd_biblioteca TO postgres;
```

### 3. Actualizar archivo de configuración

Editar `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/bd_biblioteca?currentSchema=bd_biblioteca
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: create  # Primera ejecución: create, después: update
```

### 4. Compilar y ejecutar

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar pruebas
mvn test

# Ejecutar la aplicación
mvn spring-boot:run

# O empaquetar y ejecutar JAR
mvn clean package
java -jar target/ms-biblioteca-0.0.1-SNAPSHOT.jar
```

## 📡 Endpoints de la API

### **Autenticación** (Públicos)

#### Login
```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "username": "juan_perez",
  "password": "password123"
}

Respuesta:
{
  "codigo": 200,
  "mensaje": "Login exitoso",
  "exito": true,
  "datos": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "idUsuario": 1,
    "nombre": "Juan",
    "apellido": "Pérez",
    "username": "juan_perez",
    "rol": "USUARIO"
  }
}
```

#### Registro
```http
POST /api/v1/auth/registro
Content-Type: application/json

{
  "nombre": "Carlos",
  "apellido": "López",
  "email": "carlos@example.com",
  "username": "carlos_lopez",
  "password": "password123",
  "codigoEstudiante": "EST-2024-001"
}
```

### **Libros** (Requieren autenticación)

#### Crear libro (Solo ADMIN)
```http
POST /api/v1/libros
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "descripcion": "Guía para escribir código limpio",
  "editorial": "Prentice Hall",
  "anoPublicacion": 2008,
  "genero": "Programación",
  "copiasTotales": 5
}
```

#### Obtener todos los libros
```http
GET /api/v1/libros
Authorization: Bearer {token}
```

#### Obtener libro por ID
```http
GET /api/v1/libros/{id}
Authorization: Bearer {token}
```

#### Buscar libros por título
```http
GET /api/v1/libros/buscar/titulo?titulo=Clean
Authorization: Bearer {token}
```

#### Obtener libros disponibles
```http
GET /api/v1/libros/disponibles
Authorization: Bearer {token}
```

#### Actualizar libro (Solo ADMIN)
```http
PUT /api/v1/libros/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Clean Code (Edición Actualizada)",
  ...
}
```

#### Eliminar libro (Solo ADMIN)
```http
DELETE /api/v1/libros/{id}
Authorization: Bearer {token}
```

### **Usuarios**

#### Obtener usuario por ID
```http
GET /api/v1/usuarios/{id}
Authorization: Bearer {token}
```

#### Obtener usuario por username
```http
GET /api/v1/usuarios/username/{username}
Authorization: Bearer {token}
```

#### Obtener todos los usuarios (Solo ADMIN)
```http
GET /api/v1/usuarios
Authorization: Bearer {token}
```

#### Cambiar estado de usuario (Solo ADMIN)
```http
PUT /api/v1/usuarios/{id}/estado?estado=0
Authorization: Bearer {token}
```

### **Préstamos**

#### Crear préstamo (Solo ADMIN)
```http
POST /api/v1/prestamos
Authorization: Bearer {token}
Content-Type: application/json

{
  "idUsuario": 1,
  "idLibro": 5,
  "diasPrestamo": 14
}
```

#### Obtener préstamo por ID
```http
GET /api/v1/prestamos/{id}
Authorization: Bearer {token}
```

#### Obtener préstamos por usuario
```http
GET /api/v1/prestamos/usuario/{idUsuario}
Authorization: Bearer {token}
```

#### Obtener préstamos retrasados (Solo ADMIN)
```http
GET /api/v1/prestamos/retrasados
Authorization: Bearer {token}
```

#### Procesar devolución (Solo ADMIN)
```http
PUT /api/v1/prestamos/{id}/devolver
Authorization: Bearer {token}
```

#### Renovar préstamo (Solo ADMIN)
```http
PUT /api/v1/prestamos/{id}/renovar?dias=7
Authorization: Bearer {token}
```

## 📊 Documentación Swagger

Una vez la aplicación esté ejecutándose, accede a la documentación interactiva:

```
http://localhost:8080/swagger-ui.html
```

También puedes ver la especificación OpenAPI:
```
http://localhost:8080/v3/api-docs
```

## 🔐 Seguridad

### Autenticación JWT
- **Algoritmo**: HS512
- **Tiempo de expiración**: 24 horas
- **Header requerido**: `Authorization: Bearer {token}`

### Control de Acceso por Roles
- **ADMIN**: Acceso total a todas las operaciones (crear, actualizar, eliminar, listar)
- **USUARIO**: Acceso limitado (solo consultas públicas como buscar libros y ver su historial)

### Validaciones
- Email único
- Username único
- ISBN único
- Contraseña encriptada con BCrypt
- Validaciones en cascada de DTOs

## 📝 Pruebas con Postman

### Crear colección:
1. Descargar el repositorio que incluye `postman_collection.json`
2. Importar en Postman: `File > Import > Upload Files`
3. Seleccionar las variables de entorno (URL, token, etc.)
4. Ejecutar las pruebas

### Variables de entorno recomendadas:
```json
{
  "base_url": "http://localhost:8080/api/v1",
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "admin_token": "eyJhbGciOiJIUzUxMiJ9...",
  "usuario_id": "1",
  "libro_id": "1",
  "prestamo_id": "1"
}
```

## 🧪 Ejemplo completo de flujo de trabajo

### 1. Registrar usuario
```bash
curl -X POST http://localhost:8080/api/v1/auth/registro \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "email": "juan@example.com",
    "username": "juan_perez",
    "password": "password123"
  }'
```

### 2. Hacer login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "juan_perez",
    "password": "password123"
  }'
```

### 3. Guardar el token y usarlo
```bash
TOKEN="eyJhbGciOiJIUzUxMiJ9..."

# Obtener libros disponibles
curl -X GET http://localhost:8080/api/v1/libros/disponibles \
  -H "Authorization: Bearer $TOKEN"
```

## 📈 Métricas de Calidad

- ✅ Separación clara de capas (Controller → Service → Repository)
- ✅ DTOs para transferencia de datos
- ✅ Mappers con MapStruct para conversión
- ✅ Validaciones complejas en entidades y DTOs
- ✅ Manejo centralizado de excepciones
- ✅ Transacciones gestionadas correctamente
- ✅ Querys personalizadas con @Query
- ✅ Comentarios JavaDoc en clases principales
- ✅ Logs configurados correctamente
- ✅ Código limpio y legible

## 🐛 Troubleshooting

### Error: "FATAL: Ident authentication failed for user"
**Solución**: Cambiar en `pg_hba.conf` de `ident` a `md5`:
```bash
sudo nano /etc/postgresql/*/main/pg_hba.conf
# Cambiar la línea de local a: local   all    all    md5
sudo service postgresql restart
```

### Error: "Base de datos ya existe"
**Solución**: Usar `ddl-auto: update` en `application.yaml` si ya existe

### Error: "Access Denied" en endpoints protegidos
**Solución**: Verificar token JWT válido en header `Authorization: Bearer {token}`

## 📚 Referencias y Recursos

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
- [JWT (JJWT)](https://github.com/jwtk/jjwt)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Hibernate Documentation](https://hibernate.org/)

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para cambios significativos:
1. Fork del proyecto
2. Crear rama para la feature (`git checkout -b feature/AmazingFeature`)
3. Commit cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir Pull Request

## 📄 Licencia

Este proyecto está bajo licencia **Apache License 2.0**. Ver archivo `LICENSE` para más detalles.

## 👨‍💻 Autor

**Desarrollado por**: Equipo de Desarrollo - IDAT  
**Asignatura**: Gestión de Microservicios  
**Ciclo**: Cuarto Ciclo  
**Modalidad**: Grupal (3 integrantes)

---

**Última actualización**: 17 de abril de 2026  
**Versión**: 1.0.0
