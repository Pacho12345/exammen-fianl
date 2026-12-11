package Zapatos;

import java.time.LocalDate;

public class FichaTecnica extends Entidad {

    private double cantidadRequerida;
    private MateriaPrima materiaPrima;
    private VarianteZapato varianteZapato;

    public FichaTecnica() {
    }

    public FichaTecnica(double cantidadRequerida, MateriaPrima materiaPrima, VarianteZapato varianteZapato) {
        this.cantidadRequerida = cantidadRequerida;
        this.materiaPrima = materiaPrima;
        this.varianteZapato = varianteZapato;
    }

    public double getCantidadRequerida() { return cantidadRequerida; }
    public void setCantidadRequerida(double cantidadRequerida) { this.cantidadRequerida = cantidadRequerida; }

    public MateriaPrima getMateriaPrima() { return materiaPrima; }
    public void setMateriaPrima(MateriaPrima materiaPrima) { this.materiaPrima = materiaPrima; }

    public VarianteZapato getVarianteZapato() { return varianteZapato; }
    public void setVarianteZapato(VarianteZapato varianteZapato) { this.varianteZapato = varianteZapato; }

    @Override
    public String toString() {
        return String.valueOf("FichaTecnica #" + getId() + " - " + cantidadRequerida);
    }

}
