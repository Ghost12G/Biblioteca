package pe.edu.idat.gestion.app.ms.biblioteca.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.CrearPrestamoRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.PrestamoResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Libro;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Prestamo;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Usuario;
import pe.edu.idat.gestion.app.ms.biblioteca.exception.ResourceConflictException;
import pe.edu.idat.gestion.app.ms.biblioteca.exception.ResourceNotFoundException;
import pe.edu.idat.gestion.app.ms.biblioteca.mapper.PrestamoMapper;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.LibroRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.PrestamoRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.UsuarioRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.service.PrestamoService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class PrestamoServiceImpl implements PrestamoService {
    
    @Autowired
    private PrestamoRepository prestamoRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private LibroRepository libroRepository;
    
    @Autowired
    private PrestamoMapper prestamoMapper;
    
    @Override
    public PrestamoResponse crearPrestamo(CrearPrestamoRequest request) {
        // Validar usuario
        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        
        // Validar libro
        Libro libro = libroRepository.findById(request.getIdLibro())
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado"));
        
        // Validar que hay copias disponibles
        if (libro.getCopiasDisponibles() <= 0) {
            throw new ResourceConflictException("No hay copias disponibles del libro: " + libro.getTitulo());
        }
        
        // Crear prestamo
        LocalDate fechaPrestamo = LocalDate.now();
        LocalDate fechaDevolucionEsperada = fechaPrestamo.plusDays(request.getDiasPrestamo());
        
        Prestamo prestamo = Prestamo.builder()
                .usuario(usuario)
                .libro(libro)
                .fechaPrestamo(fechaPrestamo)
                .fechaDevolucionEsperada(fechaDevolucionEsperada)
                .estadoPrestamo("ACTIVO")
                .estado(1)
                .build();
        
        prestamoRepository.save(prestamo);
        
        // Decrementar copias disponibles
        libro.setCopiasDisponibles(libro.getCopiasDisponibles() - 1);
        libroRepository.save(libro);
        
        log.info("Préstamo creado: Usuario " + usuario.getUsername() + " - Libro " + libro.getTitulo());
        
        return prestamoMapper.toResponse(prestamo);
    }
    
    @Override
    @Transactional(readOnly = true)
    public PrestamoResponse obtenerPrestamoPorId(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Préstamo no encontrado con ID: " + id));
        
        return prestamoMapper.toResponse(prestamo);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> obtenerPrestamosPorUsuario(Long idUsuario) {
        usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        
        return prestamoRepository.findByUsuarioIdUsuario(idUsuario).stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> obtenerPrestamosPorLibro(Long idLibro) {
        libroRepository.findById(idLibro)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado"));
        
        return prestamoRepository.findByLibroIdLibro(idLibro).stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> obtenerTodosPrestamos() {
        return prestamoRepository.findAll().stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> obtenerPrestamosRetrasados() {
        return prestamoRepository.findPrestamosRetrasados().stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public PrestamoResponse procesarDevolucion(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new ResourceNotFoundException("Préstamo no encontrado"));
        
        if (!"ACTIVO".equals(prestamo.getEstadoPrestamo())) {
            throw new ResourceConflictException("El préstamo no está activo");
        }
        
        // Procesar devolución
        LocalDate fechaDevolucion = LocalDate.now();
        prestamo.setFechaDevolucionReal(fechaDevolucion);
        prestamo.setEstadoPrestamo("DEVUELTO");
        
        // Detectar retraso y multa
        if (fechaDevolucion.isAfter(prestamo.getFechaDevolucionEsperada())) {
            long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(
                    prestamo.getFechaDevolucionEsperada(), 
                    fechaDevolucion
            );
            prestamo.setNotaMulta("Retraso de " + diasRetraso + " días. Multa: S/ " + (diasRetraso * 5));
        }
        
        prestamoRepository.save(prestamo);
        
        // Incrementar copias disponibles
        Libro libro = prestamo.getLibro();
        libro.setCopiasDisponibles(libro.getCopiasDisponibles() + 1);
        libroRepository.save(libro);
        
        log.info("Préstamo devuelto: ID " + idPrestamo);
        
        return prestamoMapper.toResponse(prestamo);
    }
    
    @Override
    public void renovarPrestamo(Long idPrestamo, Integer dias) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new ResourceNotFoundException("Préstamo no encontrado"));
        
        if (!"ACTIVO".equals(prestamo.getEstadoPrestamo())) {
            throw new ResourceConflictException("Solo se pueden renovar préstamos activos");
        }
        
        prestamo.setFechaDevolucionEsperada(prestamo.getFechaDevolucionEsperada().plusDays(dias));
        prestamoRepository.save(prestamo);
        
        log.info("Préstamo renovado: ID " + idPrestamo);
    }
}
