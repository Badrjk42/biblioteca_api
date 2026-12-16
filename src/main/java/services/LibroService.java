package services;

import entity.Libro;

import java.util.List;

public interface LibroService {
    List<Libro> listar();
    Libro buscar(Long id);
    Libro guardar(Libro libro);
    void eliminar(Long id);
    List<Libro> buscarPorTitulo(String titulo);
    List<Libro> buscarPorAutor(Long autorId);

}
