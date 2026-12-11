package Zapatos;

import java.time.LocalDate;

public class DetalleRecepcion extends Entidad {

    private double cantidadRecibida;
    private RecepcionCompra recepcionCompra;
    private LoteMateriaPrima loteMateriaPrima;
    private MateriaPrima materiaPrima;

    public DetalleRecepcion() {
    }

    public DetalleRecepcion(double cantidadRecibida, RecepcionCompra recepcionCompra, LoteMateriaPrima loteMateriaPrima, MateriaPrima materiaPrima) {
        this.cantidadRecibida = cantidadRecibida;
        this.recepcionCompra = recepcionCompra;
        this.loteMateriaPrima = loteMateriaPrima;
        this.materiaPrima = materiaPrima;
    }

    public double getCantidadRecibida() { return cantidadRecibida; }
    public void setCantidadRecibida(double cantidadRecibida) { this.cantidadRecibida = cantidadRecibida; }

    public RecepcionCompra getRecepcionCompra() { return recepcionCompra; }
    public void setRecepcionCompra(RecepcionCompra recepcionCompra) { this.recepcionCompra = recepcionCompra; }

    public LoteMateriaPrima getLoteMateriaPrima() { return loteMateriaPrima; }
    public void setLoteMateriaPrima(LoteMateriaPrima loteMateriaPrima) { this.loteMateriaPrima = loteMateriaPrima; }

    public MateriaPrima getMateriaPrima() { return materiaPrima; }
    public void setMateriaPrima(MateriaPrima materiaPrima) { this.materiaPrima = materiaPrima; }

    @Override
    public String toString() {
        return String.valueOf("DetalleRecepcion #" + getId() + " - " + cantidadRecibida);
    }

}
