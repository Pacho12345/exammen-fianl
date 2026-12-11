package Zapatos;

import java.time.LocalDate;

public class MateriaPrima extends Entidad {

    private String nombre;
    private String unidadMedida;
    private int stock;

    public MateriaPrima() {
    }

    public MateriaPrima(String nombre, String unidadMedida, int stock) {
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUnidadMedida() { return unidadMedida; }
    public void setUnidadMedida(String unidadMedida) { this.unidadMedida = unidadMedida; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return String.valueOf(nombre);
    }

}
