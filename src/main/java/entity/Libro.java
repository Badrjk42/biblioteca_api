package entity;

import jakarta.persistence.*;
import lombok.*;

/*Un libro puede aparecer en distintos prestamos a lo largo del tiempo*/

@Data //Evitar definir getters y setters
//@Getter
//@Setter
@Entity //Respresenta una tabla en la base de datos, cada instancia se correspondera con un registro de dicha tabla
@NoArgsConstructor
@AllArgsConstructor

public class Libro {
    @Id // clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;


    private String isbn;


    private Integer anioPublicacion;

}
