package pe.edu.idat.gestion.app.ms.biblioteca.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearLibroRequest {
    
    @NotBlank(message = "El título es requerido")
    @Size(min = 3, max = 200, message = "El título debe tener entre 3 y 200 caracteres")
    private String titulo;
    
    @NotBlank(message = "El autor es requerido")
    @Size(min = 3, max = 150, message = "El autor debe tener entre 3 y 150 caracteres")
    private String autor;
    
    @NotBlank(message = "El ISBN es requerido")
    @Size(min = 10, max = 20, message = "El ISBN debe tener entre 10 y 20 caracteres")
    private String isbn;
    
    private String descripcion;
    
    private String editorial;
    
    @Min(value = 1900, message = "El año de publicación debe ser válido")
    @Max(value = 2100, message = "El año de publicación no puede ser mayor al año actual")
    private Integer anoPublicacion;
    
    private String genero;
    
    @NotNull(message = "El número de copias es requerido")
    @Positive(message = "El número de copias debe ser mayor a 0")
    private Integer copiasTotales;
}
