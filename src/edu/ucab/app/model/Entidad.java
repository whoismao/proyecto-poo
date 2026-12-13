package edu.ucab.app.model;

import java.util.Objects;

public abstract class Entidad {
    protected String id;

    public Entidad(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entidad entidad = (Entidad) o;
        return Objects.equals(id, entidad.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}