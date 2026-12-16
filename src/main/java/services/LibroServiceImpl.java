package services;

import entity.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.LibroRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;


    @Override
    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    @Override
    public Libro buscar(Long id) {
        Optional<Libro> libro = this.libroRepository.findById(id);
        if (libro.isEmpty()){
            return null;
        }else{
            return libro.get();
        }
    }

    @Override
    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    @Override
    public void eliminar(Long id) {
        Optional<Libro> libro=libroRepository.findById(id);
        if(libro.isEmpty()){
            return;
        }else{
            libroRepository.delete(libro.get());
        }
    }

    @Override
    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    public List<Libro> buscarPorAutor(Long autorId) {
        return libroRepository.findByAutorId(autorId);
    }
}
