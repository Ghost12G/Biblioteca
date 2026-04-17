package pe.edu.idat.gestion.app.ms.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tm_prestamo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prestamo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_prestamo")
    @SequenceGenerator(name = "seq_prestamo", sequenceName = "seq_prestamo", allocationSize = 1)
    @Column(name = "niid_prestamo")
    private Long idPrestamo;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "niid_usuario", nullable = false)
    private Usuario usuario;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "niid_libro", nullable = false)
    private Libro libro;
    
    @Column(name = "dfecha_prestamo", nullable = false)
    private LocalDate fechaPrestamo;
    
    @Column(name = "dfecha_devolucion_esperada", nullable = false)
    private LocalDate fechaDevolucionEsperada;
    
    @Column(name = "dfecha_devolucion_real")
    private LocalDate fechaDevolucionReal;
    
    @Column(name = "sestado_prestamo", nullable = false, length = 20)
    private String estadoPrestamo; // ACTIVO, DEVUELTO, RETRASADO
    
    @Column(name = "snota_multa")
    private String notaMulta;
    
    @Column(name = "nestado", nullable = false)
    private Integer estado;
    
    @Column(name = "dfecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "dfecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = 1;
        }
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
        if (this.estadoPrestamo == null) {
            this.estadoPrestamo = "ACTIVO";
        }
    }
    
    @PreUpdate
    public void preUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}
