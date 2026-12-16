package services;

import entity.Prestamo;
import org.springframework.beans.factory.annotation.Autowired;
import repository.PrestamoRepository;

import java.util.List;
import java.util.Optional;

public class PrestamoServiceImpl implements PrestamoService{
    @Autowired
    private PrestamoRepository prestamoRepository;
    @Override
    public List<Prestamo> listar() {
        return prestamoRepository.findAll();
    }

    @Override
    public Prestamo buscar(Long id) {
        Optional<Prestamo> prestamo=prestamoRepository.findById(id);
        if (prestamo.isEmpty()){
            return null;
        }
        return prestamo.get();
    }

    @Override
    public Prestamo guardar(Prestamo prestamo) {
        return prestamoRepository.save(prestamo);
    }

    @Override
    public void eliminar(Prestamo prestamo) {
        prestamoRepository.delete(prestamo);
    }
}
