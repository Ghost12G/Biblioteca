package pe.edu.idat.gestion.app.ms.biblioteca.mapper;

import org.mapstruct.Mapper;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.UsuarioResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioResponse toResponse(Usuario usuario);
    Usuario toEntity(UsuarioResponse response);
}
