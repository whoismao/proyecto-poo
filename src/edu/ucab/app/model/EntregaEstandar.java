package edu.ucab.app.model;

public class EntregaEstandar implements IModalidadEntrega {
    @Override
    public double calcularCosto(double subtotal) {
        return 5.0;
    }

    @Override
    public String getNombre() {
        return "Entrega estándar";
    }
}