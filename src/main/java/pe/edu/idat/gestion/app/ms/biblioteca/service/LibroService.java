package pe.edu.idat.gestion.app.ms.biblioteca.service;

import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.CrearLibroRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.LibroResponse;

import java.util.List;

public interface LibroService {
    LibroResponse crearLibro(CrearLibroRequest request);
    LibroResponse obtenerLibroPorId(Long id);
    List<LibroResponse> obtenerTodosLibros();
    List<LibroResponse> buscarPorTitulo(String titulo);
    List<LibroResponse> buscarPorAutor(String autor);
    List<LibroResponse> obtenerLibrosDisponibles();
    LibroResponse actualizarLibro(Long id, CrearLibroRequest request);
    void eliminarLibro(Long id);
}
