package Zapatos;

import java.time.LocalDate;

public class CategoriaCliente extends Entidad {

    private String nombre;

    public CategoriaCliente() {
    }

    public CategoriaCliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return String.valueOf(nombre);
    }

}
