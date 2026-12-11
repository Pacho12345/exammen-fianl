package Zapatos;

import java.time.LocalDate;

public class EstadoPedido extends Entidad {

    private String nombre;

    public EstadoPedido() {
    }

    public EstadoPedido(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return String.valueOf(nombre);
    }

}
