package pe.edu.idat.gestion.app.ms.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tm_usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuario")
    @SequenceGenerator(name = "seq_usuario", sequenceName = "seq_usuario", allocationSize = 1)
    @Column(name = "niid_usuario")
    private Long idUsuario;
    
    @Column(name = "snombre", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "sapellido", nullable = false, length = 100)
    private String apellido;
    
    @Column(name = "semail", nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(name = "susername", nullable = false, unique = true, length = 50)
    private String username;
    
    @Column(name = "spassword", nullable = false, length = 255)
    private String password;
    
    @Column(name = "scodigo_estudiante", unique = true, length = 50)
    private String codigoEstudiante;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "niid_rol", nullable = false)
    private Rol rol;
    
    @Column(name = "nestado", nullable = false)
    private Integer estado;
    
    @Column(name = "dfecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "dfecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Prestamo> prestamos = new HashSet<>();
    
    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = 1;
        }
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
    }
    
    @PreUpdate
    public void preUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}
