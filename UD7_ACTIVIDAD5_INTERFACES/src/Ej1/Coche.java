package Ej1;

/**
 * Clase que representa un coche.
 * Implementa la interfaz Vehiculo.
 */
public class Coche implements Vehiculo {

    /** Marca del coche. */
    private String marca;

    /** Velocidad actual del coche. */
    private int velocidad;

    /**
     * Constructor del coche.
     * @param marca marca del coche.
     */
    public Coche(String marca) {
        this.marca = marca;
        this.velocidad = 0;
    }

    @Override
    public void acelerar(int incremento) {
        velocidad += incremento;
        if (velocidad > VELOCIDAD_MAXIMA) {
            velocidad = VELOCIDAD_MAXIMA;
        }
    }

    @Override
    public void frenar(int decremento) {
        velocidad -= decremento;
        if (velocidad < 0) {
            velocidad = 0;
        }
    }

    @Override
    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public String toString() {
        return "Coche [Marca=" + marca + ", Velocidad=" + velocidad + "]";
    }
}
