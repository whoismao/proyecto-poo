package edu.ucab.app.model;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.EntidadDuplicadaException;
import edu.ucab.app.exception.EntidadNoEncontradaException;
import edu.ucab.app.exception.EstadoPedidoException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido extends Entidad {
    private Cliente cliente;
    private EstadoPedido estado;
    private List<ItemPedido> items;
    private IModalidadEntrega modalidadEntrega;

    public Pedido(String id, Cliente cliente) {
        super(id);
        this.cliente = cliente;
        this.estado = EstadoPedido.CREADO;
        this.items = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public List<ItemPedido> getItems() {
        return Collections.unmodifiableList(items);
    }

    public IModalidadEntrega getModalidadEntrega() {
        return modalidadEntrega;
    }

    private void validarModificable() throws EstadoPedidoException {
        if (estado != EstadoPedido.CREADO) {
            throw new EstadoPedidoException("El pedido en estado " + estado + " no permite modificaciones.");
        }
    }

    public void agregarProducto(Producto producto, int cantidad)
            throws EstadoPedidoException, DatoInvalidoException, EntidadDuplicadaException {
        validarModificable();
        if (cantidad <= 0) {
            throw new DatoInvalidoException("La cantidad debe ser mayor que cero.");
        }
        for (ItemPedido item : items) {
            if (item.getProducto().equals(producto)) {
                throw new EntidadDuplicadaException("El producto ya está incluido en el pedido.");
            }
        }
        items.add(new ItemPedido(producto, cantidad));
    }

    public void eliminarProducto(String productoId)
            throws EstadoPedidoException, EntidadNoEncontradaException {
        validarModificable();
        ItemPedido encontrado = null;
        for (ItemPedido item : items) {
            if (item.getProducto().getId().equals(productoId)) {
                encontrado = item;
                break;
            }
        }
        if (encontrado == null) {
            throw new EntidadNoEncontradaException("El producto no se encuentra en el pedido.");
        }
        items.remove(encontrado);
    }

    public void setModalidadEntrega(IModalidadEntrega modalidadEntrega)
            throws EstadoPedidoException, DatoInvalidoException {
        validarModificable();
        if (modalidadEntrega == null) {
            throw new DatoInvalidoException("La modalidad de entrega no es válida.");
        }
        this.modalidadEntrega = modalidadEntrega;
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido item : items) {
            subtotal += item.calcularSubtotal();
        }
        return subtotal;
    }

    public double calcularCostoEntrega() {
        if (modalidadEntrega == null) {
            return 0.0;
        }
        return modalidadEntrega.calcularCosto(calcularSubtotal());
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularCostoEntrega();
    }

    public void confirmar() throws EstadoPedidoException, DatoInvalidoException {
        if (estado != EstadoPedido.CREADO) {
            throw new EstadoPedidoException("No se puede confirmar un pedido en estado " + estado + ".");
        }
        if (items.isEmpty()) {
            throw new DatoInvalidoException("No se puede confirmar un pedido vacío.");
        }
        if (modalidadEntrega == null) {
            throw new DatoInvalidoException("Debe seleccionar una modalidad de entrega antes de confirmar.");
        }
        this.estado = EstadoPedido.CONFIRMADO;
    }

    public void procesar() throws EstadoPedidoException {
        if (estado != EstadoPedido.CONFIRMADO) {
            throw new EstadoPedidoException("Solo se puede procesar un pedido en estado CONFIRMADO.");
        }
        this.estado = EstadoPedido.PROCESADO;
    }

    public void cancelar() throws EstadoPedidoException {
        if (estado != EstadoPedido.CREADO) {
            throw new EstadoPedidoException("No se puede cancelar un pedido en estado " + estado + ".");
        }
        this.estado = EstadoPedido.CANCELADO;
    }

    @Override
    public String toString() {
        String entrega = (modalidadEntrega != null) ? modalidadEntrega.getNombre() : "Sin seleccionar";
        return "Pedido [ID: " + id +
                ", Cliente: " + cliente.getNombre() +
                ", Estado: " + estado +
                ", Entrega: " + entrega +
                ", Subtotal: " + calcularSubtotal() +
                ", Total: " + calcularTotal() +
                ", Productos: " + items + "]";
    }
}