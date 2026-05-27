package Ej1;

public class CicloFormativo {

    private Ciclo ciclo;
    private String centro;

    public CicloFormativo(Ciclo ciclo, String centro) {
        this.ciclo = ciclo;
        this.centro = centro;
    }

    public Ciclo getCiclo() {
        return ciclo;
    }

    public void setCiclo(Ciclo ciclo) {
        this.ciclo = ciclo;
    }

    public String getCentro() {
        return centro;
    }

    public void setCentro(String centro) {
        this.centro = centro;
    }

    @Override
    public String toString() {
        return "CicloFormativo{ciclo=" + ciclo + ", centro='" + centro + "'}";
    }

}
