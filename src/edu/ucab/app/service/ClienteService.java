package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.EntidadDuplicadaException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.repository.IRepositorio;
import java.util.List;
import java.util.Optional;

public class ClienteService {
    private IRepositorio<Cliente> repositorio;

    public ClienteService(IRepositorio<Cliente> repositorio) {
        this.repositorio = repositorio;
    }

    public void registrarCliente(String id, String nombre)
            throws DatoInvalidoException, EntidadDuplicadaException {
        if (id == null || id.isBlank() || nombre == null || nombre.isBlank()) {
            throw new DatoInvalidoException("El ID y el nombre son obligatorios.");
        }
        if (repositorio.existe(id)) {
            throw new EntidadDuplicadaException("Ya existe un cliente con el ID: " + id);
        }
        repositorio.guardar(new Cliente(id, nombre));
    }

    public Optional<Cliente> buscarPorId(String id) {
        return repositorio.buscarPorId(id);
    }

    public List<Cliente> listarClientes() {
        return repositorio.listarTodos();
    }
}