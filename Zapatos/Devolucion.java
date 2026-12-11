package Zapatos;

import java.time.LocalDate;

public class Devolucion extends Entidad {

    private LocalDate fecha;
    private String motivo;
    private int cantidadDevuelta;
    private String estado;
    private VarianteZapato varianteZapato;
    private Factura factura;

    public Devolucion() {
    }

    public Devolucion(LocalDate fecha, String motivo, int cantidadDevuelta, String estado, VarianteZapato varianteZapato, Factura factura) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.cantidadDevuelta = cantidadDevuelta;
        this.estado = estado;
        this.varianteZapato = varianteZapato;
        this.factura = factura;
    }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public int getCantidadDevuelta() { return cantidadDevuelta; }
    public void setCantidadDevuelta(int cantidadDevuelta) { this.cantidadDevuelta = cantidadDevuelta; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public VarianteZapato getVarianteZapato() { return varianteZapato; }
    public void setVarianteZapato(VarianteZapato varianteZapato) { this.varianteZapato = varianteZapato; }

    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }

    @Override
    public String toString() {
        return String.valueOf("Devolucion #" + getId() + " - " + fecha);
    }

}
