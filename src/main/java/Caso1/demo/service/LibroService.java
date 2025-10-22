package Caso1.demo.service;
import Caso1.demo.domain.Libro;
import java.util.List;
import java.util.Optional;

public interface LibroService {
    List<Libro> obtenerTodos();
    Optional<Libro> obtenerPorId(Long id);
    Libro guardar(Libro libro);
    void eliminar(Long id);
    List<Libro> obtenerDisponibles();
}
