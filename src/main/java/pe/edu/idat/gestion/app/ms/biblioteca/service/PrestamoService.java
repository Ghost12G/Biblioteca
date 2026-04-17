package pe.edu.idat.gestion.app.ms.biblioteca.service;

import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.PrestamoResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.CrearPrestamoRequest;

import java.util.List;

public interface PrestamoService {
    PrestamoResponse crearPrestamo(CrearPrestamoRequest request);
    PrestamoResponse obtenerPrestamoPorId(Long id);
    List<PrestamoResponse> obtenerPrestamosPorUsuario(Long idUsuario);
    List<PrestamoResponse> obtenerPrestamosPorLibro(Long idLibro);
    List<PrestamoResponse> obtenerTodosPrestamos();
    List<PrestamoResponse> obtenerPrestamosRetrasados();
    PrestamoResponse procesarDevolucion(Long idPrestamo);
    void renovarPrestamo(Long idPrestamo, Integer dias);
}
