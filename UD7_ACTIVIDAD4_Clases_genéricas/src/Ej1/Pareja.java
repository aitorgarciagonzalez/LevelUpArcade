package Ej1;

/**
 * Clase genérica que representa una pareja de dos elementos del mismo tipo.
 * @param <T> tipo de los elementos almacenados
 */
public class Pareja<T> {

    private T primero;
    private T segundo;

    /**
     * Constructor que inicializa la pareja con dos valores.
     * @param primero primer elemento
     * @param segundo segundo elemento
     */
    public Pareja(T primero, T segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    /** @return el primer elemento */
    public T getPrimero() {
        return primero;
    }

    /** @param primero nuevo valor para el primer elemento */
    public void setPrimero(T primero) {
        this.primero = primero;
    }

    /** @return el segundo elemento */
    public T getSegundo() {
        return segundo;
    }

    /** @param segundo nuevo valor para el segundo elemento */
    public void setSegundo(T segundo) {
        this.segundo = segundo;
    }

    /**
     * Intercambia los valores de la pareja.
     */
    public void intercambiar() {
        T aux = primero;
        primero = segundo;
        segundo = aux;
    }

    @Override
    public String toString() {
        return "Pareja [primero=" + primero + ", segundo=" + segundo + "]";
    }
}
