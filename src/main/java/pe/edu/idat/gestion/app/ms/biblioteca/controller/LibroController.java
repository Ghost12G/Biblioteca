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
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.CrearLibroRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.ApiResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.LibroResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.service.LibroService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/libros")
@Tag(name = "Libros", description = "Endpoints para gestión de libros en la biblioteca")
@SecurityRequirement(name = "bearer-jwt")
public class LibroController {
    
    @Autowired
    private LibroService libroService;
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Crear libro", description = "Crea un nuevo libro en el catálogo (solo ADMIN)")
    public ResponseEntity<ApiResponse> crearLibro(@Valid @RequestBody CrearLibroRequest request) {
        try {
            LibroResponse libroResponse = libroService.crearLibro(request);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(201)
                    .mensaje("Libro creado exitosamente")
                    .datos(libroResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error al crear libro: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(400)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    @Operation(summary = "Obtener todos los libros", description = "Retorna un listado de todos los libros disponibles")
    public ResponseEntity<ApiResponse> obtenerTodos() {
        try {
            List<LibroResponse> libros = libroService.obtenerTodosLibros();
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libros obtenidos exitosamente")
                    .datos(libros)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener libros: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al obtener libros")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener libro por ID", description = "Retorna los detalles de un libro específico")
    public ResponseEntity<ApiResponse> obtenerPorId(@PathVariable Long id) {
        try {
            LibroResponse libroResponse = libroService.obtenerLibroPorId(id);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libro obtenido exitosamente")
                    .datos(libroResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener libro: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(404)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/buscar/titulo")
    @Operation(summary = "Buscar libros por título", description = "Busca libros que contengan el título especificado")
    public ResponseEntity<ApiResponse> buscarPorTitulo(@RequestParam String titulo) {
        try {
            List<LibroResponse> libros = libroService.buscarPorTitulo(titulo);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libros encontrados")
                    .datos(libros)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al buscar libros: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al buscar libros")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/buscar/autor")
    @Operation(summary = "Buscar libros por autor", description = "Busca libros que contengan el autor especificado")
    public ResponseEntity<ApiResponse> buscarPorAutor(@RequestParam String autor) {
        try {
            List<LibroResponse> libros = libroService.buscarPorAutor(autor);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libros encontrados")
                    .datos(libros)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al buscar libros: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al buscar libros")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/disponibles")
    @Operation(summary = "Obtener libros disponibles", description = "Retorna solo los libros que tienen copias disponibles")
    public ResponseEntity<ApiResponse> obtenerDisponibles() {
        try {
            List<LibroResponse> libros = libroService.obtenerLibrosDisponibles();
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libros disponibles obtenidos exitosamente")
                    .datos(libros)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener libros disponibles: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al obtener libros disponibles")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualizar libro", description = "Actualiza los datos de un libro existente (solo ADMIN)")
    public ResponseEntity<ApiResponse> actualizar(@PathVariable Long id,
                                                  @Valid @RequestBody CrearLibroRequest request) {
        try {
            LibroResponse libroResponse = libroService.actualizarLibro(id, request);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libro actualizado exitosamente")
                    .datos(libroResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al actualizar libro: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(400)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar libro", description = "Elimina un libro del catálogo (solo ADMIN)")
    public ResponseEntity<ApiResponse> eliminar(@PathVariable Long id) {
        try {
            libroService.eliminarLibro(id);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Libro eliminado exitosamente")
                    .datos(null)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al eliminar libro: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(404)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
}
