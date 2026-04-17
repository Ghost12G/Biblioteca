package pe.edu.idat.gestion.app.ms.biblioteca.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibroResponse {
    private Long idLibro;
    private String titulo;
    private String autor;
    private String isbn;
    private String descripcion;
    private String editorial;
    private Integer anoPublicacion;
    private String genero;
    private Integer copiasDisponibles;
    private Integer copiasTotales;
    private Integer estado;
}
