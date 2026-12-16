package services;

import entity.Autor;
import org.springframework.beans.factory.annotation.Autowired;
import repository.AutorRepository;

import java.util.List;
import java.util.Optional;

public class AutorServiceImpl implements AutorService{
    @Autowired
    private AutorRepository autorRepository;
    @Override
    public List<Autor> listar() {
        return autorRepository.findAll();
    }

    @Override
    public Autor buscar(Long id) {
        Optional<Autor> autor=autorRepository.findById(id);
        if (autor.isEmpty()){
            return null;
        }else{
            return autor.get();
        }
    }

    @Override
    public Autor guardar(Autor autor) {
        return autorRepository.save(autor);
    }

    @Override
    public void eliminar(Autor autor) {
        autorRepository.delete(autor);
    }
}
