package edu.ucab.app.repository;

import edu.ucab.app.model.Entidad;
import java.util.List;
import java.util.Optional;

public interface IRepositorio<T extends Entidad> {
    void guardar(T entidad);
    Optional<T> buscarPorId(String id);
    List<T> listarTodos();
    boolean existe(String id);
}
