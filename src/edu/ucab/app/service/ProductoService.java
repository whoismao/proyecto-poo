package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.EntidadDuplicadaException;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.IRepositorio;
import java.util.List;
import java.util.Optional;

public class ProductoService {
    private IRepositorio<Producto> repositorio;

    public ProductoService(IRepositorio<Producto> repositorio) {
        this.repositorio = repositorio;
    }

    public void registrarProducto(String id, String descripcion, double precio)
            throws DatoInvalidoException, EntidadDuplicadaException {
        if (id == null || id.isBlank() || descripcion == null || descripcion.isBlank()) {
            throw new DatoInvalidoException("El ID y la descripción son obligatorios.");
        }
        if (precio <= 0) {
            throw new DatoInvalidoException("El precio debe ser mayor que cero.");
        }
        if (repositorio.existe(id)) {
            throw new EntidadDuplicadaException("Ya existe un producto con el ID: " + id);
        }
        repositorio.guardar(new Producto(id, descripcion, precio));
    }

    public Optional<Producto> buscarPorId(String id) {
        return repositorio.buscarPorId(id);
    }

    public List<Producto> listarProductos() {
        return repositorio.listarTodos();
    }
}