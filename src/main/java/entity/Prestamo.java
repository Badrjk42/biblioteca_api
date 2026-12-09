package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //Define getters y setters
@Entity //Hace que la clase de java  se corresponda con la tabla de la base de datos
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {
    @Id //Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "FechaPrestamo",nullable = false)
    private String fechaPrestamo;


    private String fechaDevolucion;



}
