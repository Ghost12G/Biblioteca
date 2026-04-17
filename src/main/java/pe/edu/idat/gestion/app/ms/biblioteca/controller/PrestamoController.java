package pe.edu.idat.gestion.app.ms.biblioteca.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.CrearPrestamoRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.ApiResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.PrestamoResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.service.PrestamoService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/prestamos")
@Tag(name = "Préstamos", description = "Endpoints para gestión de préstamos y devoluciones de libros")
@SecurityRequirement(name = "bearer-jwt")
public class PrestamoController {
    
    @Autowired
    private PrestamoService prestamoService;
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Crear préstamo", description = "Crea un nuevo préstamo de libro (solo ADMIN)")
    public ResponseEntity<ApiResponse> crearPrestamo(@Valid @RequestBody CrearPrestamoRequest request) {
        try {
            PrestamoResponse prestamoResponse = prestamoService.crearPrestamo(request);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(201)
                    .mensaje("Préstamo creado exitosamente")
                    .datos(prestamoResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error al crear préstamo: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(400)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener préstamo por ID", description = "Retorna los detalles de un préstamo específico")
    public ResponseEntity<ApiResponse> obtenerPorId(@PathVariable Long id) {
        try {
            PrestamoResponse prestamoResponse = prestamoService.obtenerPrestamoPorId(id);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Préstamo obtenido exitosamente")
                    .datos(prestamoResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener préstamo: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(404)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Obtener todos los préstamos", description = "Retorna un listado de todos los préstamos (solo ADMIN)")
    public ResponseEntity<ApiResponse> obtenerTodos() {
        try {
            List<PrestamoResponse> prestamos = prestamoService.obtenerTodosPrestamos();
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Préstamos obtenidos exitosamente")
                    .datos(prestamos)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener préstamos: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al obtener préstamos")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/usuario/{idUsuario}")
    @Operation(summary = "Obtener préstamos por usuario", description = "Retorna todos los préstamos de un usuario específico")
    public ResponseEntity<ApiResponse> obtenerPorUsuario(@PathVariable Long idUsuario) {
        try {
            List<PrestamoResponse> prestamos = prestamoService.obtenerPrestamosPorUsuario(idUsuario);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Préstamos del usuario obtenidos exitosamente")
                    .datos(prestamos)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener préstamos: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(404)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/libro/{idLibro}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Obtener préstamos por libro", description = "Retorna todos los préstamos de un libro específico (solo ADMIN)")
    public ResponseEntity<ApiResponse> obtenerPorLibro(@PathVariable Long idLibro) {
        try {
            List<PrestamoResponse> prestamos = prestamoService.obtenerPrestamosPorLibro(idLibro);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Préstamos del libro obtenidos exitosamente")
                    .datos(prestamos)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener préstamos: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(404)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/retrasados")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Obtener préstamos retrasados", description = "Retorna todos los préstamos que no han sido devueltos en la fecha límite (solo ADMIN)")
    public ResponseEntity<ApiResponse> obtenerRetrasados() {
        try {
            List<PrestamoResponse> prestamos = prestamoService.obtenerPrestamosRetrasados();
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Préstamos retrasados obtenidos exitosamente")
                    .datos(prestamos)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener préstamos retrasados: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al obtener préstamos retrasados")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping("/{id}/devolver")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Procesar devolución", description = "Registra la devolución de un préstamo (solo ADMIN)")
    public ResponseEntity<ApiResponse> procesarDevolucion(@PathVariable Long id) {
        try {
            PrestamoResponse prestamoResponse = prestamoService.procesarDevolucion(id);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Devolución procesada exitosamente")
                    .datos(prestamoResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al procesar devolución: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(400)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }
    
    @PutMapping("/{id}/renovar")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Renovar préstamo", description = "Extiende la fecha de devolución de un préstamo (solo ADMIN)")
    public ResponseEntity<ApiResponse> renovarPrestamo(@PathVariable Long id,
                                                       @RequestParam Integer dias) {
        try {
            prestamoService.renovarPrestamo(id, dias);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Préstamo renovado exitosamente")
                    .datos(null)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al renovar préstamo: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(400)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }
}
