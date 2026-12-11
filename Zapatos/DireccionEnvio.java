package Zapatos;

import java.time.LocalDate;

public class DireccionEnvio extends Entidad {

    private String direccion;
    private String ciudad;
    private String departamento;
    private long contacto;
    private Cliente cliente;

    public DireccionEnvio() {
    }

    public DireccionEnvio(String direccion, String ciudad, String departamento, long contacto, Cliente cliente) {
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.departamento = departamento;
        this.contacto = contacto;
        this.cliente = cliente;
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public long getContacto() { return contacto; }
    public void setContacto(long contacto) { this.contacto = contacto; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    @Override
    public String toString() {
        return String.valueOf("DireccionEnvio #" + getId() + " - " + direccion);
    }

}
