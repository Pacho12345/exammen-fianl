package Zapatos;

import java.time.LocalDate;

public class Factura extends Entidad {

    private String numeroFactura;
    private LocalDate fechaEmision;
    private double subtotal;
    private double impuestos;
    private double total;
    private Pedido pedido;

    public Factura() {
    }

    public Factura(String numeroFactura, LocalDate fechaEmision, double subtotal, double impuestos, double total, Pedido pedido) {
        this.numeroFactura = numeroFactura;
        this.fechaEmision = fechaEmision;
        this.subtotal = subtotal;
        this.impuestos = impuestos;
        this.total = total;
        this.pedido = pedido;
    }

    public String getNumeroFactura() { return numeroFactura; }
    public void setNumeroFactura(String numeroFactura) { this.numeroFactura = numeroFactura; }

    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getImpuestos() { return impuestos; }
    public void setImpuestos(double impuestos) { this.impuestos = impuestos; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    @Override
    public String toString() {
        return String.valueOf("Factura #" + getId() + " - " + numeroFactura);
    }

}
