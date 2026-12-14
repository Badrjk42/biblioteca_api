package repository;

import entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    List<Libro> findByAutorId(Long autorId);
    
    /*@Query(name = "SELECT * from Libro WHERE autor = :autor")
    List<Libro> listaLibrosPorAutor(@Param("autor") String nombre);*/

    List<Libro> findByAutorId(Long autor_id);
    
}
