package pe.edu.idat.gestion.app.ms.biblioteca.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrestamoResponse {
    private Long idPrestamo;
    private Long idUsuario;
    private String nombreUsuario;
    private Long idLibro;
    private String tituloLibro;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaPrestamo;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaDevolucionEsperada;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaDevolucionReal;
    private String estadoPrestamo;
    private String notaMulta;
    private Integer estado;
}
