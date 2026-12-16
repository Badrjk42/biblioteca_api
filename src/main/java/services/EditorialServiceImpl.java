package services;

import entity.Editorial;
import org.springframework.beans.factory.annotation.Autowired;
import repository.EditorialRepository;

import java.util.List;
import java.util.Optional;

public class EditorialServiceImpl implements EditorialService{
    @Autowired
    private EditorialRepository editorialRepository;

    @Override
    public List<Editorial> listar() {
        return editorialRepository.findAll();
    }

    @Override
    public Editorial buscar(Long id) {
        Optional<Editorial> editorial=editorialRepository.findById(id);
        if(editorial.isEmpty()){
            return null;
        }else{
            return editorial.get();
        }
    }

    @Override
    public Editorial guardar(Editorial editorial) {
        return editorialRepository.save(editorial);
    }

    @Override
    public void eliminar(Editorial editorial) {
        editorialRepository.delete(editorial);
    }
}
