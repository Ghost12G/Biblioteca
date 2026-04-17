package pe.edu.idat.gestion.app.ms.biblioteca.mapper;

import org.mapstruct.Mapper;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.LibroResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Libro;

@Mapper(componentModel = "spring")
public interface LibroMapper {
    LibroResponse toResponse(Libro libro);
    Libro toEntity(LibroResponse response);
}
