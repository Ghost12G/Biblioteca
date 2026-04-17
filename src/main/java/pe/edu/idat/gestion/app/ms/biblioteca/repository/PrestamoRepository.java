package pe.edu.idat.gestion.app.ms.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Prestamo;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByUsuarioIdUsuario(Long idUsuario);
    List<Prestamo> findByLibroIdLibro(Long idLibro);
    List<Prestamo> findByEstadoPrestamo(String estadoPrestamo);
    
    @Query("SELECT p FROM Prestamo p WHERE p.usuario.idUsuario = :idUsuario AND p.estadoPrestamo = 'ACTIVO'")
    List<Prestamo> findPrestamosActivosPorUsuario(@Param("idUsuario") Long idUsuario);
    
    @Query("SELECT p FROM Prestamo p WHERE p.estadoPrestamo = 'ACTIVO' AND p.fechaDevolucionEsperada < CURRENT_DATE")
    List<Prestamo> findPrestamosRetrasados();
    
    Boolean existsByLibroIdLibroAndEstadoPrestamo(Long idLibro, String estadoPrestamo);
}
