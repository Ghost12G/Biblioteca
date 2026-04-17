package pe.edu.idat.gestion.app.ms.biblioteca.dto.auth;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private String token;
    private String type;
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private String username;
    private String rol;
    private String mensaje;
}
