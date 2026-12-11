package Zapatos;

import java.time.LocalDate;

public class LoteMateriaPrima extends Entidad {

    private long codigoLote;
    private LocalDate fechaIngreso;
    private double cantidad;
    private Proveedor proveedor;
    private Bodega bodega;
    private MateriaPrima materiaPrima;

    public LoteMateriaPrima() {
    }

    public LoteMateriaPrima(long codigoLote, LocalDate fechaIngreso, double cantidad, Proveedor proveedor, Bodega bodega, MateriaPrima materiaPrima) {
        this.codigoLote = codigoLote;
        this.fechaIngreso = fechaIngreso;
        this.cantidad = cantidad;
        this.proveedor = proveedor;
        this.bodega = bodega;
        this.materiaPrima = materiaPrima;
    }

    public long getCodigoLote() { return codigoLote; }
    public void setCodigoLote(long codigoLote) { this.codigoLote = codigoLote; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public double getCantidad() { return cantidad; }
    public void setCantidad(double cantidad) { this.cantidad = cantidad; }

    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    public Bodega getBodega() { return bodega; }
    public void setBodega(Bodega bodega) { this.bodega = bodega; }

    public MateriaPrima getMateriaPrima() { return materiaPrima; }
    public void setMateriaPrima(MateriaPrima materiaPrima) { this.materiaPrima = materiaPrima; }

    @Override
    public String toString() {
        return String.valueOf("LoteMateriaPrima #" + getId() + " - " + codigoLote);
    }

}
