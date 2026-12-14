package entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private String nacionalidad;

    @JsonIgnore
    @OneToMany
    private List<Libro> libros = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "editorial_id")
    private Editorial editorial;


}
