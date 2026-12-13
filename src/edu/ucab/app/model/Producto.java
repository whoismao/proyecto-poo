package edu.ucab.app.model;

public class Producto extends Entidad {
    private String descripcion;
    private double precio;

    public Producto(String id, String descripcion, double precio) {
        super(id);
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Producto [ID: " + id + ", Descripción: " + descripcion + ", Precio: " + precio + "]";
    }
}