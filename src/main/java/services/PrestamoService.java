package services;

import entity.Prestamo;

import java.util.List;

public interface PrestamoService {
    List<Prestamo> listar();
    Prestamo buscar(Long id);
    Prestamo guardar(Prestamo prestamo);
    void eliminar(Prestamo prestamo);
}
