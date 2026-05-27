package Ej1;

/**
 * Interfaz que representa un vehículo genérico.
 * Define métodos para acelerar, frenar y obtener la velocidad.
 * Incluye una constante con la velocidad máxima permitida.
 */
public interface Vehiculo {

    /** Velocidad máxima permitida para cualquier vehículo. */
    int VELOCIDAD_MAXIMA = 120;

    /**
     * Aumenta la velocidad del vehículo.
     * @param incremento cantidad a aumentar.
     */
    void acelerar(int incremento);

    /**
     * Reduce la velocidad del vehículo.
     * @param decremento cantidad a disminuir.
     */
    void frenar(int decremento);

    /**
     * Devuelve la velocidad actual del vehículo.
     * @return velocidad actual.
     */
    int getVelocidad();
}