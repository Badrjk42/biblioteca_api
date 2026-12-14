package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data //Define getters y setters
@Entity //Hace que la clase de java  se corresponda con la tabla de la base de datos
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {
    @Id //Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "FechaPrestamo",nullable = false)
    private LocalDate fechaPrestamo;

    @Column(name="FechaPrestamo", nullable =false)
    private LocalDate fechaDevolucion;

    @ManyToOne
    @JoinColumn(name="libro_id")
    private Libro libro;

    @ManyToOne
    @JoinColumn(name="socio_id")
    private Socio socio;



}
