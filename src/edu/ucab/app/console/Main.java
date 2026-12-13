package edu.ucab.app.console;

import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.IRepositorio;
import edu.ucab.app.repository.RepositorioMemoria;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;

public class Main {
    public static void main(String[] args) {
        IRepositorio<Cliente> clienteRepo = new RepositorioMemoria<>();
        IRepositorio<Producto> productoRepo = new RepositorioMemoria<>();
        IRepositorio<Pedido> pedidoRepo = new RepositorioMemoria<>();

        ClienteService clienteService = new ClienteService(clienteRepo);
        ProductoService productoService = new ProductoService(productoRepo);
        PedidoService pedidoService = new PedidoService(pedidoRepo, clienteRepo, productoRepo);

        ConsolaApp app = new ConsolaApp(clienteService, productoService, pedidoService);
        app.iniciar();
    }
}