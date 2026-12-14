package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data //Define getters y setters
@Entity //Hace que la clase de java  se corresponda con la tabla de la base de datos
@NoArgsConstructor
@AllArgsConstructor
public class Editorial {
    @Id //Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;
    @Column(name = "direccion")
    private String direccion;

    @OneToMany(mappedBy = "editorial")
    private List<Libro> libros = new ArrayList<>();

    @OneToMany
    @JoinColumn(name = "libro_id")
    private List<Libro> libro=new ArrayList<>();



}
