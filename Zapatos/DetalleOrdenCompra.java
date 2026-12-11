package Zapatos;

import java.time.LocalDate;

public class DetalleOrdenCompra extends Entidad {

    private double cantidad;
    private double precioUnitario;
    private OrdenCompra ordenCompra;
    private MateriaPrima materiaPrima;

    public DetalleOrdenCompra() {
    }

    public DetalleOrdenCompra(double cantidad, double precioUnitario, OrdenCompra ordenCompra, MateriaPrima materiaPrima) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.ordenCompra = ordenCompra;
        this.materiaPrima = materiaPrima;
    }

    public double getCantidad() { return cantidad; }
    public void setCantidad(double cantidad) { this.cantidad = cantidad; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public OrdenCompra getOrdenCompra() { return ordenCompra; }
    public void setOrdenCompra(OrdenCompra ordenCompra) { this.ordenCompra = ordenCompra; }

    public MateriaPrima getMateriaPrima() { return materiaPrima; }
    public void setMateriaPrima(MateriaPrima materiaPrima) { this.materiaPrima = materiaPrima; }

    @Override
    public String toString() {
        return String.valueOf("DetalleOrdenCompra #" + getId() + " - " + cantidad);
    }

}
