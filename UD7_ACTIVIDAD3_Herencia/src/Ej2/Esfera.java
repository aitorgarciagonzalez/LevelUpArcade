package Ej2;

public class Esfera extends Cuerpo {

    private float radio;

    public Esfera(float radio, Color color) {
        super(color);
        this.radio = radio;
    }

    public float getRadio() {
        return radio;
    }

    public void setRadio(float radio) {
        this.radio = radio;
    }

    @Override
    public void calcularSuperficie() {
        superficie = (float)(4 * Math.PI * radio * radio);
    }

    @Override
    public void calcularVolumen() {
        volumen = (float)((4.0/3.0) * Math.PI * radio * radio * radio);
    }

    @Override
    public String toString() {
        return super.toString() + ", Radio: " + radio;
    }
}
