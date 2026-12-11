package Zapatos;

public class EtapaProduccion extends Entidad {

    private String nombre;
    private OrdenProduccion ordenProduccion;

    public EtapaProduccion() {
    }

    public EtapaProduccion(String nombre) {
        this.nombre = nombre;
    }

    public EtapaProduccion(String nombre, OrdenProduccion ordenProduccion) {
        this.nombre = nombre;
        this.ordenProduccion = ordenProduccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public OrdenProduccion getOrdenProduccion() {
        return ordenProduccion;
    }

    public void setOrdenProduccion(OrdenProduccion ordenProduccion) {
        this.ordenProduccion = ordenProduccion;
    }

    @Override
    public String toString() {
        return String.valueOf(nombre);
    }
}