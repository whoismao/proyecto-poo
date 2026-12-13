package edu.ucab.app.console;

import edu.ucab.app.exception.NegocioException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.EntregaEstandar;
import edu.ucab.app.model.EntregaExpress;
import edu.ucab.app.model.EstadoPedido;
import edu.ucab.app.model.IModalidadEntrega;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.model.RetiroEstablecimiento;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;
import java.util.List;
import java.util.Scanner;

public class ConsolaApp {
    private ClienteService clienteService;
    private ProductoService productoService;
    private PedidoService pedidoService;
    private Scanner scanner;

    public ConsolaApp(
            ClienteService clienteService,
            ProductoService productoService,
            PedidoService pedidoService) {
        this.clienteService = clienteService;
        this.productoService = productoService;
        this.pedidoService = pedidoService;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE PEDIDOS ===");
            System.out.println("1. Clientes");
            System.out.println("2. Productos");
            System.out.println("3. Pedidos");
            System.out.println("4. Consultas");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1" -> menuClientes();
                case "2" -> menuProductos();
                case "3" -> menuPedidos();
                case "4" -> menuConsultas();
                case "5" -> ejecutando = false;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void menuClientes() {
        System.out.println("\n--- CLIENTES ---");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Listar clientes");
        System.out.print("Opción: ");
        String opcion = scanner.nextLine();

        try {
            if ("1".equals(opcion)) {
                System.out.print("ID del cliente: ");
                String id = scanner.nextLine();
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();
                clienteService.registrarCliente(id, nombre);
                System.out.println("Cliente registrado correctamente.");
            } else if ("2".equals(opcion)) {
                List<Cliente> clientes = clienteService.listarClientes();
                if (clientes.isEmpty()) {
                    System.out.println("No hay clientes registrados.");
                } else {
                    for (Cliente c : clientes) {
                        System.out.println(c);
                    }
                }
            }
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void menuProductos() {
        System.out.println("\n--- PRODUCTOS ---");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.print("Opción: ");
        String opcion = scanner.nextLine();

        try {
            if ("1".equals(opcion)) {
                System.out.print("ID del producto: ");
                String id = scanner.nextLine();
                System.out.print("Descripción: ");
                String descripcion = scanner.nextLine();
                System.out.print("Precio: ");
                double precio = Double.parseDouble(scanner.nextLine());
                productoService.registrarProducto(id, descripcion, precio);
                System.out.println("Producto registrado correctamente.");
            } else if ("2".equals(opcion)) {
                List<Producto> productos = productoService.listarProductos();
                if (productos.isEmpty()) {
                    System.out.println("No hay productos registrados.");
                } else {
                    for (Producto p : productos) {
                        System.out.println(p);
                    }
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un valor numérico válido.");
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void menuPedidos() {
        System.out.println("\n--- PEDIDOS ---");
        System.out.println("1. Crear pedido");
        System.out.println("2. Agregar producto a pedido");
        System.out.println("3. Eliminar producto de pedido");
        System.out.println("4. Seleccionar modalidad de entrega");
        System.out.println("5. Confirmar pedido");
        System.out.println("6. Procesar pedido");
        System.out.println("7. Cancelar pedido");
        System.out.print("Opción: ");
        String opcion = scanner.nextLine();

        try {
            switch (opcion) {
                case "1" -> {
                    System.out.print("ID del pedido: ");
                    String pedidoId = scanner.nextLine();
                    System.out.print("ID del cliente: ");
                    String clienteId = scanner.nextLine();
                    pedidoService.crearPedido(pedidoId, clienteId);
                    System.out.println("Pedido creado.");
                }
                case "2" -> {
                    System.out.print("ID del pedido: ");
                    String pedidoId = scanner.nextLine();
                    System.out.print("ID del producto: ");
                    String productoId = scanner.nextLine();
                    System.out.print("Cantidad: ");
                    int cantidad = Integer.parseInt(scanner.nextLine());
                    pedidoService.agregarProducto(pedidoId, productoId, cantidad);
                    System.out.println("Producto agregado.");
                }
                case "3" -> {
                    System.out.print("ID del pedido: ");
                    String pedidoId = scanner.nextLine();
                    System.out.print("ID del producto: ");
                    String productoId = scanner.nextLine();
                    pedidoService.eliminarProducto(pedidoId, productoId);
                    System.out.println("Producto eliminado.");
                }
                case "4" -> {
                    System.out.print("ID del pedido: ");
                    String pedidoId = scanner.nextLine();
                    IModalidadEntrega modalidad = elegirModalidad();
                    pedidoService.seleccionarModalidadEntrega(pedidoId, modalidad);
                    System.out.println("Modalidad asignada.");
                }
                case "5" -> {
                    System.out.print("ID del pedido: ");
                    pedidoService.confirmarPedido(scanner.nextLine());
                    System.out.println("Pedido confirmado.");
                }
                case "6" -> {
                    System.out.print("ID del pedido: ");
                    pedidoService.procesarPedido(scanner.nextLine());
                    System.out.println("Pedido procesado.");
                }
                case "7" -> {
                    System.out.print("ID del pedido: ");
                    pedidoService.cancelarPedido(scanner.nextLine());
                    System.out.println("Pedido cancelado.");
                }
                default -> System.out.println("Opción inválida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número entero válido.");
        } catch (NegocioException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private IModalidadEntrega elegirModalidad() {
        System.out.println("1. Retiro en establecimiento");
        System.out.println("2. Entrega estándar");
        System.out.println("3. Entrega express");
        System.out.print("Opción: ");
        String opcion = scanner.nextLine();
        return switch (opcion) {
            case "1" -> new RetiroEstablecimiento();
            case "2" -> new EntregaEstandar();
            case "3" -> new EntregaExpress();
            default -> null;
        };
    }

    private void menuConsultas() {
        System.out.println("\n--- CONSULTAS DE PEDIDOS ---");
        System.out.println("1. Buscar por ID");
        System.out.println("2. Listar todos");
        System.out.println("3. Listar por cliente");
        System.out.println("4. Listar por estado");
        System.out.print("Opción: ");
        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1" -> {
                System.out.print("ID del pedido: ");
                String id = scanner.nextLine();
                pedidoService.buscarPorId(id).ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Pedido no encontrado.")
                );
            }
            case "2" -> mostrarListaPedidos(pedidoService.listarTodos());
            case "3" -> {
                System.out.print("ID del cliente: ");
                mostrarListaPedidos(pedidoService.listarPorCliente(scanner.nextLine()));
            }
            case "4" -> {
                System.out.print("Estado (CREADO, CONFIRMADO, PROCESADO, CANCELADO): ");
                try {
                    EstadoPedido estado = EstadoPedido.valueOf(scanner.nextLine().toUpperCase());
                    mostrarListaPedidos(pedidoService.listarPorEstado(estado));
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: Estado no reconocido.");
                }
            }
            default -> System.out.println("Opción inválida.");
        }
    }

    private void mostrarListaPedidos(List<Pedido> pedidos) {
        if (pedidos.isEmpty()) {
            System.out.println("No se encontraron pedidos.");
        } else {
            for (Pedido p : pedidos) {
                System.out.println(p);
            }
        }
    }
}