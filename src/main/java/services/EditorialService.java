package services;

import entity.Editorial;

import java.util.List;

public interface EditorialService {
    List<Editorial> listar();
    Editorial buscar(Long id);
    Editorial guardar(Editorial editorial);
    void eliminar(Editorial editorial);

}
