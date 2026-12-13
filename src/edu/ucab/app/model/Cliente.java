package edu.ucab.app.model;

public class Cliente extends Entidad {
    private String nombre;

    public Cliente(String id, String nombre) {
        super(id);
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Cliente [ID: " + id + ", Nombre: " + nombre + "]";
    }
}