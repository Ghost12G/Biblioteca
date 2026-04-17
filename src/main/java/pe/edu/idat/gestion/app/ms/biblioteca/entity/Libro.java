package pe.edu.idat.gestion.app.ms.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tm_libro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Libro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_libro")
    @SequenceGenerator(name = "seq_libro", sequenceName = "seq_libro", allocationSize = 1)
    @Column(name = "niid_libro")
    private Long idLibro;
    
    @Column(name = "stitle", nullable = false, length = 200)
    private String titulo;
    
    @Column(name = "sautor", nullable = false, length = 150)
    private String autor;
    
    @Column(name = "sisbn", unique = true, nullable = false, length = 20)
    private String isbn;
    
    @Column(name = "sdescripcion", length = 500)
    private String descripcion;
    
    @Column(name = "seditorial", length = 100)
    private String editorial;
    
    @Column(name = "nano_publicacion")
    private Integer anoPublicacion;
    
    @Column(name = "sgenero", length = 50)
    private String genero;
    
    @Column(name = "ncopias_disponibles", nullable = false)
    private Integer copiasDisponibles;
    
    @Column(name = "ncopias_totales", nullable = false)
    private Integer copiasTotales;
    
    @Column(name = "nestado", nullable = false)
    private Integer estado;
    
    @Column(name = "dfecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "dfecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Prestamo> prestamos = new HashSet<>();
    
    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = 1;
        }
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
        if (this.copiasDisponibles == null) {
            this.copiasDisponibles = this.copiasTotales;
        }
    }
    
    @PreUpdate
    public void preUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}
