package entity;


/**
 *Un libro se puede prestar muchas veces, por lo tanto aparece en varios prestamos
 */
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //Define getters y setters
@Entity //Hace que la clase de java  se corresponda con la tabla de la base de datos
@NoArgsConstructor
@AllArgsConstructor
public class Libro {
    @Id //Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "tituloLibro",nullable = false)
    private String titulo;

    @Column(name = "isbn")
    private String isbn;

    @Column(name = "anioPublicacion")
    private Integer anioPublicacion;
    @ManyToOne
    @JoinColumn(name = "editorial_id")
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "editorial_id")
    private Editorial editorial;


}