package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "nombreAutor",nullable = false)
    private String nombre;

    @Column(name="nacionalidad")
    private String nacionalidad;

    @ManyToOne
    @JoinColumn(name = "editorial_id")
    private Editorial editorial;


}
