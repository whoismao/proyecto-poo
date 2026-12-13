package edu.ucab.app.repository;

import edu.ucab.app.model.Entidad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioMemoria<T extends Entidad> implements IRepositorio<T> {
    private Map<String, T> almacenamiento = new HashMap<>();

    @Override
    public void guardar(T entidad) {
        almacenamiento.put(entidad.getId(), entidad);
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        return Optional.ofNullable(almacenamiento.get(id));
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(almacenamiento.values());
    }

    @Override
    public boolean existe(String id) {
        return almacenamiento.containsKey(id);
    }
}