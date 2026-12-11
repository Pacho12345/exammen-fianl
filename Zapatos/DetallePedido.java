package Zapatos;

import java.time.LocalDate;

public class DetallePedido extends Entidad {

    private int cantidad;
    private double precioUnitario;
    private Pedido pedido;
    private VarianteZapato varianteZapato;

    public DetallePedido() {
    }

    public DetallePedido(int cantidad, double precioUnitario, Pedido pedido, VarianteZapato varianteZapato) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.pedido = pedido;
        this.varianteZapato = varianteZapato;
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public VarianteZapato getVarianteZapato() { return varianteZapato; }
    public void setVarianteZapato(VarianteZapato varianteZapato) { this.varianteZapato = varianteZapato; }

    @Override
    public String toString() {
        return String.valueOf("DetallePedido #" + getId() + " - " + cantidad);
    }

}
