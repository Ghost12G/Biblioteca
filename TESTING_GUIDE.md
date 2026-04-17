# Guía de Pruebas y Validación - ms-biblioteca

Esta guía te ayudará a probar todos los endpoints de la API de forma sistemática usando **Postman** o **cURL**.

## 📋 Tabla de Contenidos

1. [Prerrequisitos](#prerrequisitos)
2. [Variables de Entorno](#variables-de-entorno)
3. [Flujo Base de Pruebas](#flujo-base-de-pruebas)
4. [Pruebas por Módulo](#pruebas-por-módulo)
5. [Casos Especiales](#casos-especiales)

---

## Prerrequisitos

✅ Aplicación ejecutándose en `http://localhost:8080`  
✅ PostgreSQL conectado y base de datos creada  
✅ Postman instalado (o usar cURL en terminal)  

---

## Variables de Entorno

En Postman, crear un Environment con estas variables:

```json
{
  "base_url": "http://localhost:8080/api/v1",
  "admin_token": "",
  "user_token": "",
  "user_id": "",
  "libro_id": "",
  "prestamo_id": ""
}
```

---

## Flujo Base de Pruebas

### 1️⃣ Registro de Usuario (USUARIO)

**Método**: `POST`  
**URL**: `{{base_url}}/auth/registro`  
**Headers**:
```
Content-Type: application/json
```

**Body**:
```json
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "email": "juan@ejemplo.com",
  "username": "juan_perez",
  "password": "password123",
  "codigoEstudiante": "EST-2024-001"
}
```

**Response Esperado** (201):
```json
{
  "codigo": 201,
  "mensaje": "Registro exitoso",
  "exito": true,
  "datos": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "idUsuario": 2,
    "nombre": "Juan",
    "apellido": "Pérez",
    "username": "juan_perez",
    "rol": "USUARIO"
  }
}
```

**Guardar en variable**: `user_token` con el valor del token  
**Guardar en variable**: `user_id` con el valor de `idUsuario`

---

### 2️⃣ Login (Credenciales Admin predeterminadas)

**Método**: `POST`  
**URL**: `{{base_url}}/auth/login`  
**Headers**:
```
Content-Type: application/json
```

**Body**:
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response Esperado** (200):
```json
{
  "codigo": 200,
  "mensaje": "Login exitoso",
  "exito": true,
  "datos": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "type": "Bearer",
    "idUsuario": 1,
    "nombre": "Admin",
    "apellido": "Sistema",
    "username": "admin",
    "rol": "ADMIN"
  }
}
```

**Guardar en variable**: `admin_token` con el valor del token

---

## Pruebas por Módulo

### 📚 MÓDULO LIBROS

#### Crear Libro ✅ (Solo ADMIN)

**Método**: `POST`  
**URL**: `{{base_url}}/libros`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body**:
```json
{
  "titulo": "Domain-Driven Design",
  "autor": "Eric Evans",
  "isbn": "978-0321125675",
  "descripcion": "Diseño orientado al dominio de negocio",
  "editorial": "Addison-Wesley",
  "anoPublicacion": 2003,
  "genero": "Arquitectura",
  "copiasTotales": 3
}
```

**Response Esperado** (201):
```json
{
  "codigo": 201,
  "mensaje": "Libro creado exitosamente",
  "exito": true,
  "datos": {
    "idLibro": 6,
    "titulo": "Domain-Driven Design",
    "autor": "Eric Evans",
    "isbn": "978-0321125675",
    "copiasDisponibles": 3,
    "copiasTotales": 3,
    "estado": 1
  }
}
```

**Guardar en variable**: `libro_id` = `6`

---

#### Obtener Todos los Libros ✅

**Método**: `GET`  
**URL**: `{{base_url}}/libros`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

**Response Esperado** (200):
```json
{
  "codigo": 200,
  "mensaje": "Libros obtenidos exitosamente",
  "exito": true,
  "datos": [
    {
      "idLibro": 1,
      "titulo": "Clean Code",
      "autor": "Robert C. Martin",
      ...
    },
    ...
  ]
}
```

---

#### Obtener Libro por ID ✅

**Método**: `GET`  
**URL**: `{{base_url}}/libros/{{libro_id}}`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

**Response Esperado** (200):
```json
{
  "codigo": 200,
  "mensaje": "Libro obtenido exitosamente",
  "exito": true,
  "datos": {
    "idLibro": 1,
    "titulo": "Clean Code",
    ...
  }
}
```

---

#### Buscar por Título ✅

**Método**: `GET`  
**URL**: `{{base_url}}/libros/buscar/titulo?titulo=Clean`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

**Response Esperado** (200): Array de libros que coincidan

---

#### Obtener Libros Disponibles ✅

**Método**: `GET`  
**URL**: `{{base_url}}/libros/disponibles`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

---

#### Actualizar Libro ✅ (Solo ADMIN)

**Método**: `PUT`  
**URL**: `{{base_url}}/libros/{{libro_id}}`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body**:
```json
{
  "titulo": "Domain-Driven Design (Actualizado)",
  "autor": "Eric Evans",
  "isbn": "978-0321125675",
  "copiasTotales": 5
}
```

---

#### Eliminar Libro ✅ (Solo ADMIN)

**Método**: `DELETE`  
**URL**: `{{base_url}}/libros/{{libro_id}}`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

**Response Esperado** (200):
```json
{
  "codigo": 200,
  "mensaje": "Libro eliminado exitosamente",
  "exito": true
}
```

---

### 👥 MÓDULO USUARIOS

#### Obtener Usuario por ID ✅

**Método**: `GET`  
**URL**: `{{base_url}}/usuarios/{{user_id}}`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

---

#### Obtener Usuario por Username ✅

**Método**: `GET`  
**URL**: `{{base_url}}/usuarios/username/juan_perez`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

---

#### Obtener Todos los Usuarios ✅ (Solo ADMIN)

**Método**: `GET`  
**URL**: `{{base_url}}/usuarios`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

---

#### Cambiar Estado de Usuario ✅ (Solo ADMIN)

**Método**: `PUT`  
**URL**: `{{base_url}}/usuarios/{{user_id}}/estado?estado=0`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

**Parámetros Query**:
- `estado`: 1 (activo), 0 (inactivo)

---

### 📦 MÓDULO PRÉSTAMOS

#### Crear Préstamo ✅ (Solo ADMIN)

**Método**: `POST`  
**URL**: `{{base_url}}/prestamos`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body**:
```json
{
  "idUsuario": 2,
  "idLibro": 1,
  "diasPrestamo": 14
}
```

**Response Esperado** (201):
```json
{
  "codigo": 201,
  "mensaje": "Préstamo creado exitosamente",
  "exito": true,
  "datos": {
    "idPrestamo": 1,
    "idUsuario": 2,
    "nombreUsuario": "Juan Pérez",
    "idLibro": 1,
    "tituloLibro": "Clean Code",
    "fechaPrestamo": "2024-04-17",
    "fechaDevolucionEsperada": "2024-05-01",
    "estadoPrestamo": "ACTIVO",
    "estado": 1
  }
}
```

**Guardar en variable**: `prestamo_id` = `1`

---

#### Obtener Préstamo por ID ✅

**Método**: `GET`  
**URL**: `{{base_url}}/prestamos/{{prestamo_id}}`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

---

#### Obtener Préstamos del Usuario ✅

**Método**: `GET`  
**URL**: `{{base_url}}/prestamos/usuario/{{user_id}}`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

---

#### Obtener Todos los Préstamos ✅ (Solo ADMIN)

**Método**: `GET`  
**URL**: `{{base_url}}/prestamos`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

---

#### Obtener Préstamos Retrasados ✅ (Solo ADMIN)

**Método**: `GET`  
**URL**: `{{base_url}}/prestamos/retrasados`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

---

#### Procesar Devolución ✅ (Solo ADMIN)

**Método**: `PUT`  
**URL**: `{{base_url}}/prestamos/{{prestamo_id}}/devolver`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

**Response Esperado** (200):
```json
{
  "codigo": 200,
  "mensaje": "Devolución procesada exitosamente",
  "exito": true,
  "datos": {
    "idPrestamo": 1,
    "estadoPrestamo": "DEVUELTO",
    "fechaDevolucionReal": "2024-04-17",
    "notaMulta": null
  }
}
```

---

#### Renovar Préstamo ✅ (Solo ADMIN)

**Método**: `PUT`  
**URL**: `{{base_url}}/prestamos/{{prestamo_id}}/renovar?dias=7`  
**Headers**:
```
Authorization: Bearer {{admin_token}}
```

---

## Casos Especiales

### ❌ Prueba: Usuario sin Token

**Método**: `GET`  
**URL**: `{{base_url}}/libros`  
**Sin Header** (sin `Authorization`)

**Response Esperado** (401):
```json
{
  "codigo": 401,
  "mensaje": "Token no válido",
  "exito": false
}
```

---

### ❌ Prueba: Token Inválido

**Método**: `GET`  
**URL**: `{{base_url}}/libros`  
**Headers**:
```
Authorization: Bearer token_invalido_123
```

**Response Esperado** (401):
```json
{
  "codigo": 401,
  "mensaje": "Token no válido",
  "exito": false
}
```

---

### ❌ Prueba: USUARIO intenta operación de ADMIN

**Método**: `POST`  
**URL**: `{{base_url}}/libros`  
**Headers**:
```
Authorization: Bearer {{user_token}}
Content-Type: application/json
```

**Response Esperado** (403):
```json
{
  "codigo": 403,
  "mensaje": "Acceso denegado",
  "exito": false
}
```

---

### ❌ Prueba: Email duplicado en registro

**Método**: `POST`  
**URL**: `{{base_url}}/auth/registro`  
**Body**:
```json
{
  "nombre": "Otro",
  "apellido": "Usuario",
  "email": "juan@ejemplo.com",  // ← Email ya existe
  "username": "otro_usuario",
  "password": "password123"
}
```

**Response Esperado** (409):
```json
{
  "codigo": 409,
  "mensaje": "El email ya está registrado",
  "exito": false
}
```

---

### ❌ Prueba: ISBN duplicado

**Método**: `POST`  
**URL**: `{{base_url}}/libros`  
**Body**:
```json
{
  "titulo": "Otro Libro",
  "autor": "Otro Autor",
  "isbn": "978-0132350884",  // ← ISBN ya existe
  "copiasTotales": 5
}
```

**Response Esperado** (409):
```json
{
  "codigo": 409,
  "mensaje": "Ya existe un libro con el ISBN: 978-0132350884",
  "exito": false
}
```

---

### ❌ Prueba: Validación fallida (campo requerido vacío)

**Método**: `POST`  
**URL**: `{{base_url}}/libros`  
**Body**:
```json
{
  "titulo": "",  // ← En blanco
  "autor": "Autor",
  "isbn": "123"
}
```

**Response Esperado** (400):
```json
{
  "codigo": 400,
  "mensaje": "Validación fallida",
  "exito": false,
  "datos": {
    "titulo": "El título es requerido"
  }
}
```

---

### ❌ Prueba: Recurso no encontrado

**Método**: `GET`  
**URL**: `{{base_url}}/libros/99999`  
**Headers**:
```
Authorization: Bearer {{user_token}}
```

**Response Esperado** (404):
```json
{
  "codigo": 404,
  "mensaje": "Libro no encontrado con ID: 99999",
  "exito": false
}
```

---

## Checklist de Validación

- [ ] Registro de usuario sin errores
- [ ] Login con credenciales correctas
- [ ] Login falla con contraseña incorrecta
- [ ] Crear libro como ADMIN
- [ ] Crear libro como USUARIO falla
- [ ] Obtener libros disponibles
- [ ] Crear préstamo
- [ ] Crear préstamo sin copias disponibles falla
- [ ] Procesar devolución correctamente
- [ ] Multiuser con permisos diferentes
- [ ] Token expirado rechaza solicitud
- [ ] Validaciones de entrada funcionan
- [ ] Manejo de excepciones devuelve respuestas consistentes
- [ ] Swagger/OpenAPI funciona en `/swagger-ui.html`

---

## Exportar como Colección Postman

1. En Postman, hacer clic en el botón **Export**
2. Seleccionar formato **Collection v2.1**
3. Guardar como `postman_collection.json`
4. Compartir con el equipo

---

**Última actualización**: 17 de abril de 2026  
**Versión**: 1.0.0
