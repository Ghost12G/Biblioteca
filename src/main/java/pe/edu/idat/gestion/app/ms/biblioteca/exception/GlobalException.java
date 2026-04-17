package pe.edu.idat.gestion.app.ms.biblioteca.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.ApiResponse;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> manejarRecursoNoEncontrado(
            ResourceNotFoundException ex, WebRequest request) {
        
        ApiResponse apiResponse = ApiResponse.builder()
                .codigo(404)
                .mensaje(ex.getMessage())
                .datos(null)
                .exito(false)
                .build();
        
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ApiResponse> manejarConflictoRecurso(
            ResourceConflictException ex, WebRequest request) {
        
        ApiResponse apiResponse = ApiResponse.builder()
                .codigo(409)
                .mensaje(ex.getMessage())
                .datos(null)
                .exito(false)
                .build();
        
        return new ResponseEntity<>(apiResponse, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> manejarValidacion(
            MethodArgumentNotValidException ex, WebRequest request) {
        
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String nombreCampo = ((FieldError) error).getField();
            String mensaje = error.getDefaultMessage();
            errores.put(nombreCampo, mensaje);
        });
        
        ApiResponse apiResponse = ApiResponse.builder()
                .codigo(400)
                .mensaje("Validación fallida")
                .datos(errores)
                .exito(false)
                .build();
        
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse> manejarAutenticacion(
            AuthenticationException ex, WebRequest request) {
        
        ApiResponse apiResponse = ApiResponse.builder()
                .codigo(401)
                .mensaje("Credenciales inválidas")
                .datos(null)
                .exito(false)
                .build();
        
        return new ResponseEntity<>(apiResponse, HttpStatus.UNAUTHORIZED);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> manejarExcepcionGeneral(
            Exception ex, WebRequest request) {
        
        ApiResponse apiResponse = ApiResponse.builder()
                .codigo(500)
                .mensaje("Error interno del servidor: " + ex.getMessage())
                .datos(null)
                .exito(false)
                .build();
        
        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
