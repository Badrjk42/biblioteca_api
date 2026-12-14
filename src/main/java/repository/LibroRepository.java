package repository;

import entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    @Query(name = "SELECT * FROM Libro from nombre = :autor")
    List<Libro> listaLibroPorAutor(@Param("autor")String nombre);

    List<Libro> findByAutorId(Long autor_id);
    
}
