package pe.edu.idat.gestion.app.ms.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tm_rol")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_rol")
    @SequenceGenerator(name = "seq_rol", sequenceName = "seq_rol", allocationSize = 1)
    @Column(name = "niid_rol")
    private Long idRol;
    
    @Column(name = "snom_rol", nullable = false, unique = true, length = 50)
    private String nombreRol;
    
    @Column(name = "sdescripcion", length = 255)
    private String descripcion;
    
    @Column(name = "nestado", nullable = false)
    private Integer estado;
    
    @OneToMany(mappedBy = "rol", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Usuario> usuarios = new HashSet<>();
    
    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = 1;
        }
    }
}
