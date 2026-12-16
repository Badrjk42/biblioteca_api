package services;

import entity.Socio;

import java.util.List;

public interface SocioService {
    List<Socio> listar();
    Socio buscar(Long id);
    Socio guardar(Socio socio);
    void eliminar(Long id);
}
