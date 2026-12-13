package edu.ucab.app.model;

public class EntregaExpress implements IModalidadEntrega {
    @Override
    public double calcularCosto(double subtotal) {
        return 10.0 + (subtotal * 0.05);
    }

    @Override
    public String getNombre() {
        return "Entrega express";
    }
}