package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data //Define getters y setters
@Entity //Hace que la clase de java  se corresponda con la tabla de la base de datos
@NoArgsConstructor
@AllArgsConstructor
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "nombreSocio",nullable = false)
    private String nombre;


    @Column(name= "email",nullable = false)
    private String email;


    @Column(name= "telefono",nullable = false)
    private int telefono;

    @OneToMany
    @JoinColumn(name = "prestamo_id")
    private Prestamo prestamo;

}
