package pe.edu.idat.gestion.app.ms.biblioteca.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearPrestamoRequest {
    
    @NotNull(message = "El ID del usuario es requerido")
    @Positive(message = "El ID del usuario debe ser válido")
    private Long idUsuario;
    
    @NotNull(message = "El ID del libro es requerido")
    @Positive(message = "El ID del libro debe ser válido")
    private Long idLibro;
    
    @NotNull(message = "La cantidad de días es requerida")
    @Positive(message = "La cantidad de días debe ser mayor a 0")
    @Max(value = 30, message = "El préstamo máximo es 30 días")
    private Integer diasPrestamo;
}
