package pe.edu.idat.gestion.app.ms.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Libro;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    Optional<Libro> findByIsbn(String isbn);
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    List<Libro> findByAutorContainingIgnoreCase(String autor);
    List<Libro> findByGenero(String genero);
    
    @Query("SELECT l FROM Libro l WHERE l.copiasDisponibles > 0 AND l.estado = 1")
    List<Libro> findLibrosDisponibles();
    
    Boolean existsByIsbn(String isbn);
}
