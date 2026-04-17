package pe.edu.idat.gestion.app.ms.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByCodigoEstudiante(String codigoEstudiante);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}
