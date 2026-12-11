package Zapatos;

import java.time.LocalDate;

public class Contrato extends Entidad {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double salarioPactado;
    private Trabajador trabajador;
    private TipoContrato tipoContrato;

    public Contrato() {
    }

    public Contrato(LocalDate fechaInicio, LocalDate fechaFin, double salarioPactado, Trabajador trabajador, TipoContrato tipoContrato) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.salarioPactado = salarioPactado;
        this.trabajador = trabajador;
        this.tipoContrato = tipoContrato;
    }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public double getSalarioPactado() { return salarioPactado; }
    public void setSalarioPactado(double salarioPactado) { this.salarioPactado = salarioPactado; }

    public Trabajador getTrabajador() { return trabajador; }
    public void setTrabajador(Trabajador trabajador) { this.trabajador = trabajador; }

    public TipoContrato getTipoContrato() { return tipoContrato; }
    public void setTipoContrato(TipoContrato tipoContrato) { this.tipoContrato = tipoContrato; }

    @Override
    public String toString() {
        return String.valueOf("Contrato #" + getId() + " - " + fechaInicio);
    }

}
