package pe.edu.idat.gestion.app.ms.biblioteca.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse {
    private Integer codigo;
    private String mensaje;
    private Object datos;
    private Boolean exito;
}
