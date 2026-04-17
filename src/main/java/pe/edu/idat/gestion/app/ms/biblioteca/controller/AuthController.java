package pe.edu.idat.gestion.app.ms.biblioteca.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.auth.LoginRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.auth.LoginResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.RegistroUsuarioRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.ApiResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.service.AuthService;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticación", description = "Endpoints para login y registro de usuarios")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    @Operation(summary = "Login de usuario", description = "Autentica un usuario y retorna un token JWT")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Login exitoso"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Credenciales inválidas")
    })
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            LoginResponse loginResponse = authService.login(loginRequest);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(200)
                    .mensaje(loginResponse.getMensaje())
                    .datos(loginResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error en login: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(401)
                    .mensaje("Credenciales inválidas")
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.UNAUTHORIZED);
        }
    }
    
    @PostMapping("/registro")
    @Operation(summary = "Registro de usuario", description = "Crea un nuevo usuario en el sistema")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "El usuario o email ya existe")
    })
    public ResponseEntity<ApiResponse> registro(@Valid @RequestBody RegistroUsuarioRequest registroRequest) {
        try {
            LoginResponse loginResponse = authService.registro(registroRequest);
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(201)
                    .mensaje(loginResponse.getMensaje())
                    .datos(loginResponse)
                    .exito(true)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error en registro: " + e.getMessage());
            
            ApiResponse apiResponse = ApiResponse.builder()
                    .codigo(409)
                    .mensaje(e.getMessage())
                    .datos(null)
                    .exito(false)
                    .build();
            
            return new ResponseEntity<>(apiResponse, HttpStatus.CONFLICT);
        }
    }
}
