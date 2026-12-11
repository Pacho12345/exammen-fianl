package Zapatos;

import java.util.Objects;

/** Clase base: todas las entidades tienen un identificador (clave primaria). */
public abstract class Entidad {

    private int id;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entidad e = (Entidad) o;
        return id != 0 && id == e.id;
    }

    @Override
    public int hashCode() { return Objects.hash(getClass().getName(), id); }
}
