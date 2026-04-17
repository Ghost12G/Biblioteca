package pe.edu.idat.gestion.app.ms.biblioteca.mapper;

import org.mapstruct.Mapper;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.PrestamoResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Prestamo;

@Mapper(componentModel = "spring")
public interface PrestamoMapper {
    
    default PrestamoResponse toResponse(Prestamo prestamo) {
        if (prestamo == null) {
            return null;
        }
        
        return PrestamoResponse.builder()
                .idPrestamo(prestamo.getIdPrestamo())
                .idUsuario(prestamo.getUsuario().getIdUsuario())
                .nombreUsuario(prestamo.getUsuario().getNombre() + " " + prestamo.getUsuario().getApellido())
                .idLibro(prestamo.getLibro().getIdLibro())
                .tituloLibro(prestamo.getLibro().getTitulo())
                .fechaPrestamo(prestamo.getFechaPrestamo())
                .fechaDevolucionEsperada(prestamo.getFechaDevolucionEsperada())
                .fechaDevolucionReal(prestamo.getFechaDevolucionReal())
                .estadoPrestamo(prestamo.getEstadoPrestamo())
                .notaMulta(prestamo.getNotaMulta())
                .estado(prestamo.getEstado())
                .build();
    }
}
