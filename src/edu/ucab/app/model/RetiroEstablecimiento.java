package edu.ucab.app.model;

public class RetiroEstablecimiento implements IModalidadEntrega {
    @Override
    public double calcularCosto(double subtotal) {
        return 0.0;
    }

    @Override
    public String getNombre() {
        return "Retiro en establecimiento";
    }
}