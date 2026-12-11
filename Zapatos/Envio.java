package Zapatos;

import java.time.LocalDate;

public class Envio extends Entidad {

    private long numeroGuia;
    private LocalDate fechaEnvio;
    private LocalDate fechaEntrega;
    private String estado;
    private Pedido pedido;
    private Vehiculo vehiculo;
    private DireccionEnvio direccionEnvio;

    public Envio() {
    }

    public Envio(long numeroGuia, LocalDate fechaEnvio, LocalDate fechaEntrega, String estado, Pedido pedido, Vehiculo vehiculo, DireccionEnvio direccionEnvio) {
        this.numeroGuia = numeroGuia;
        this.fechaEnvio = fechaEnvio;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.pedido = pedido;
        this.vehiculo = vehiculo;
        this.direccionEnvio = direccionEnvio;
    }

    public long getNumeroGuia() { return numeroGuia; }
    public void setNumeroGuia(long numeroGuia) { this.numeroGuia = numeroGuia; }

    public LocalDate getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDate fechaEnvio) { this.fechaEnvio = fechaEnvio; }

    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }

    public DireccionEnvio getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(DireccionEnvio direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    @Override
    public String toString() {
        return String.valueOf("Envio #" + getId() + " - " + numeroGuia);
    }

}
