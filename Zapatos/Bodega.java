package Zapatos;

import java.time.LocalDate;

public class Bodega extends Entidad {

    private long codigo;
    private String nombre;
    private String ubicacion;

    public Bodega() {
    }

    public Bodega(long codigo, String nombre, String ubicacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public long getCodigo() { return codigo; }
    public void setCodigo(long codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public String toString() {
        return String.valueOf(nombre);
    }

}
