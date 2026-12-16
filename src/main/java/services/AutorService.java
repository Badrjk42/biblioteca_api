package services;

import entity.Autor;

import java.util.List;

public interface AutorService {
    List<Autor> listar();
    Autor buscar(Long id);
    Autor guardar(Autor autor);
    void eliminar(Autor autor);
}
