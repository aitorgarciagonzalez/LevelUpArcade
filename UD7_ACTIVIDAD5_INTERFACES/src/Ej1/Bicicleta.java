package Ej1;

/**
 * Clase que representa una bicicleta.
 * Implementa la interfaz Vehiculo.
 */
public class Bicicleta implements Vehiculo {

    /** Tipo de bicicleta (montaña, carretera, etc.). */
    private String tipo;

    /** Velocidad actual de la bicicleta. */
    private int velocidad;

    /**
     * Constructor de la bicicleta.
     * @param tipo tipo de bicicleta.
     */
    public Bicicleta(String tipo) {
        this.tipo = tipo;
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
        return "Bicicleta [Tipo=" + tipo + ", Velocidad=" + velocidad + "]";
    }
}

