package pe.edu.idat.gestion.app.ms.biblioteca.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.CrearLibroRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.LibroResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Libro;
import pe.edu.idat.gestion.app.ms.biblioteca.exception.ResourceConflictException;
import pe.edu.idat.gestion.app.ms.biblioteca.exception.ResourceNotFoundException;
import pe.edu.idat.gestion.app.ms.biblioteca.mapper.LibroMapper;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.LibroRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.service.LibroService;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class LibroServiceImpl implements LibroService {
    
    @Autowired
    private LibroRepository libroRepository;
    
    @Autowired
    private LibroMapper libroMapper;
    
    @Override
    public LibroResponse crearLibro(CrearLibroRequest request) {
        // Validar que el ISBN no exista
        if (libroRepository.existsByIsbn(request.getIsbn())) {
            throw new ResourceConflictException("Ya existe un libro con el ISBN: " + request.getIsbn());
        }
        
        Libro libro = Libro.builder()
                .titulo(request.getTitulo())
                .autor(request.getAutor())
                .isbn(request.getIsbn())
                .descripcion(request.getDescripcion())
                .editorial(request.getEditorial())
                .anoPublicacion(request.getAnoPublicacion())
                .genero(request.getGenero())
                .copiasTotales(request.getCopiasTotales())
                .copiasDisponibles(request.getCopiasTotales())
                .estado(1)
                .build();
        
        libroRepository.save(libro);
        
        log.info("Libro creado: " + libro.getTitulo());
        
        return libroMapper.toResponse(libro);
    }
    
    @Override
    public LibroResponse obtenerLibroPorId(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con ID: " + id));
        
        return libroMapper.toResponse(libro);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<LibroResponse> obtenerTodosLibros() {
        return libroRepository.findAll().stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<LibroResponse> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo).stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<LibroResponse> buscarPorAutor(String autor) {
        return libroRepository.findByAutorContainingIgnoreCase(autor).stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<LibroResponse> obtenerLibrosDisponibles() {
        return libroRepository.findLibrosDisponibles().stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public LibroResponse actualizarLibro(Long id, CrearLibroRequest request) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con ID: " + id));
        
        // Validar ISBN si cambió
        if (!libro.getIsbn().equals(request.getIsbn()) && libroRepository.existsByIsbn(request.getIsbn())) {
            throw new ResourceConflictException("Ya existe un libro con el ISBN: " + request.getIsbn());
        }
        
        libro.setTitulo(request.getTitulo());
        libro.setAutor(request.getAutor());
        libro.setIsbn(request.getIsbn());
        libro.setDescripcion(request.getDescripcion());
        libro.setEditorial(request.getEditorial());
        libro.setAnoPublicacion(request.getAnoPublicacion());
        libro.setGenero(request.getGenero());
        libro.setCopiasTotales(request.getCopiasTotales());
        
        libroRepository.save(libro);
        
        log.info("Libro actualizado: " + libro.getTitulo());
        
        return libroMapper.toResponse(libro);
    }
    
    @Override
    public void eliminarLibro(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con ID: " + id));
        
        libroRepository.delete(libro);
        
        log.info("Libro eliminado: " + libro.getTitulo());
    }
}
