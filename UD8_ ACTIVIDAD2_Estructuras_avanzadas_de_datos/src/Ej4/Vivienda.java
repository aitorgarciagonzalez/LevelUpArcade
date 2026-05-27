package Ej4;

public class Vivienda {
    private String codigo;
    private String tipo; // "casa" o "piso"
    private double comision;
    private boolean piscina;

    public Vivienda(String codigo, String tipo, double comision, boolean piscina) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.comision = comision;
        this.piscina = piscina;
    }

    public String getTipo() { return tipo; }
    public double getComision() { return comision; }
    public boolean tienePiscina() { return piscina; }

    @Override
    public String toString() {
        return codigo + " - " + tipo + " - Comisión: " + comision + "€ - Piscina: " + piscina;
    }
}

