package pe.edu.idat.gestion.app.ms.biblioteca.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponse {
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private String email;
    private String username;
    private String codigoEstudiante;
    private String rol;
    private Integer estado;
}
