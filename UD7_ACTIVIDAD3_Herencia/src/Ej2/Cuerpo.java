package Ej2;

public abstract class Cuerpo {

    protected float superficie;
    protected float volumen;
    protected Color color;

    public Cuerpo(Color color) {
        this.color = color;
    }

    public abstract void calcularSuperficie();
    public abstract void calcularVolumen();

    @Override
    public String toString() {
        return "Color: " + color +
               ", Superficie: " + superficie +
               ", Volumen: " + volumen;
    }
}
