package Zapatos;

import java.time.LocalDate;

public class Cliente extends Persona {

    private CategoriaCliente categoriaCliente;

    public Cliente() {
    }

    public Cliente(String nombre, String apellido, long numeroDocumento, String direccion, long telefono, String correo, TipoDocumento tipoDocumento, CategoriaCliente categoriaCliente) {
        super(nombre, apellido, numeroDocumento, direccion, telefono, correo, tipoDocumento);
        this.categoriaCliente = categoriaCliente;
    }

    public CategoriaCliente getCategoriaCliente() { return categoriaCliente; }
    public void setCategoriaCliente(CategoriaCliente categoriaCliente) { this.categoriaCliente = categoriaCliente; }

}
