package pe.edu.idat.gestion.app.ms.biblioteca.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.ApiResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.UsuarioResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.service.UsuarioService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/usuarios")
@Tag(name = "Usuarios", description = "Endpoints para gestión de usuarios")
@SecurityRequirement(name = "bearer-jwt")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener usuario por ID", description = "Retorna los detalles de un usuario específico")
    public ResponseEntity<ApiResponse> obtenerPorId(@PathVariable Long id) {
        try {
            UsuarioResponse usuarioResponse = usuarioService.obtenerUsuarioPorId(id);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Usuario obtenido exitosamente")
                    .datos(usuarioResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener usuario: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(404)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/username/{username}")
    @Operation(summary = "Obtener usuario por username", description = "Retorna los detalles de un usuario específico por su username")
    public ResponseEntity<ApiResponse> obtenerPorUsername(@PathVariable String username) {
        try {
            UsuarioResponse usuarioResponse = usuarioService.obtenerUsuarioPorUsername(username);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Usuario obtenido exitosamente")
                    .datos(usuarioResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener usuario: " + e.getMessage());
            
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
    @Operation(summary = "Obtener todos los usuarios", description = "Retorna un listado de todos los usuarios (solo ADMIN)")
    public ResponseEntity<ApiResponse> obtenerTodos() {
        try {
            List<UsuarioResponse> usuarios = usuarioService.obtenerTodosUsuarios();
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Usuarios obtenidos exitosamente")
                    .datos(usuarios)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al obtener usuarios: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(500)
                    .mensaje("Error al obtener usuarios")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Cambiar estado de usuario", description = "Activa o desactiva un usuario (solo ADMIN)")
    public ResponseEntity<ApiResponse> cambiarEstado(@PathVariable Long id,
                                                     @RequestParam Integer estado) {
        try {
            usuarioService.cambiarEstadoUsuario(id, estado);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje("Estado del usuario actualizado")
                    .datos(null)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al cambiar estado: " + e.getMessage());
            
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
