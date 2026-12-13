package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.EntidadDuplicadaException;
import edu.ucab.app.exception.EntidadNoEncontradaException;
import edu.ucab.app.exception.EstadoPedidoException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.EstadoPedido;
import edu.ucab.app.model.IModalidadEntrega;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.IRepositorio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PedidoService {
    private IRepositorio<Pedido> pedidoRepo;
    private IRepositorio<Cliente> clienteRepo;
    private IRepositorio<Producto> productoRepo;

    public PedidoService(
            IRepositorio<Pedido> pedidoRepo,
            IRepositorio<Cliente> clienteRepo,
            IRepositorio<Producto> productoRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
        this.productoRepo = productoRepo;
    }

    public void crearPedido(String pedidoId, String clienteId)
            throws DatoInvalidoException, EntidadDuplicadaException, EntidadNoEncontradaException {
        if (pedidoId == null || pedidoId.isBlank()) {
            throw new DatoInvalidoException("El ID del pedido es obligatorio.");
        }
        if (pedidoRepo.existe(pedidoId)) {
            throw new EntidadDuplicadaException("Ya existe un pedido con el ID: " + pedidoId);
        }
        Cliente cliente = clienteRepo.buscarPorId(clienteId)
                .orElseThrow(() -> new EntidadNoEncontradaException("Cliente no encontrado: " + clienteId));
        pedidoRepo.guardar(new Pedido(pedidoId, cliente));
    }

    private Pedido obtenerPedido(String pedidoId) throws EntidadNoEncontradaException {
        return pedidoRepo.buscarPorId(pedidoId)
                .orElseThrow(() -> new EntidadNoEncontradaException("Pedido no encontrado: " + pedidoId));
    }

    public void agregarProducto(String pedidoId, String productoId, int cantidad)
            throws EntidadNoEncontradaException, EstadoPedidoException, DatoInvalidoException, EntidadDuplicadaException {
        Pedido pedido = obtenerPedido(pedidoId);
        Producto producto = productoRepo.buscarPorId(productoId)
                .orElseThrow(() -> new EntidadNoEncontradaException("Producto no encontrado: " + productoId));
        pedido.agregarProducto(producto, cantidad);
    }

    public void eliminarProducto(String pedidoId, String productoId)
            throws EntidadNoEncontradaException, EstadoPedidoException {
        Pedido pedido = obtenerPedido(pedidoId);
        pedido.eliminarProducto(productoId);
    }

    public void seleccionarModalidadEntrega(String pedidoId, IModalidadEntrega modalidad)
            throws EntidadNoEncontradaException, EstadoPedidoException, DatoInvalidoException {
        Pedido pedido = obtenerPedido(pedidoId);
        pedido.setModalidadEntrega(modalidad);
    }

    public void confirmarPedido(String pedidoId)
            throws EntidadNoEncontradaException, EstadoPedidoException, DatoInvalidoException {
        obtenerPedido(pedidoId).confirmar();
    }

    public void procesarPedido(String pedidoId)
            throws EntidadNoEncontradaException, EstadoPedidoException {
        obtenerPedido(pedidoId).procesar();
    }

    public void cancelarPedido(String pedidoId)
            throws EntidadNoEncontradaException, EstadoPedidoException {
        obtenerPedido(pedidoId).cancelar();
    }

    public Optional<Pedido> buscarPorId(String pedidoId) {
        return pedidoRepo.buscarPorId(pedidoId);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepo.listarTodos();
    }

    public List<Pedido> listarPorCliente(String clienteId) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : pedidoRepo.listarTodos()) {
            if (pedido.getCliente().getId().equals(clienteId)) {
                resultado.add(pedido);
            }
        }
        return resultado;
    }

    public List<Pedido> listarPorEstado(EstadoPedido estado) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : pedidoRepo.listarTodos()) {
            if (pedido.getEstado() == estado) {
                resultado.add(pedido);
            }
        }
        return resultado;
    }
}