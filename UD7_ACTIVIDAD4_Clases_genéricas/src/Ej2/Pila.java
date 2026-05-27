package Ej2;

/**
 * Clase genérica que implementa una pila LIFO de tamaño fijo (5 elementos).
 * @param <E> tipo de los elementos almacenados en la pila
 */
public class Pila<E> {

    private E[] elementos;
    private int cima;

    /**
     * Constructor: inicializa la pila vacía.
     */
    @SuppressWarnings("unchecked")
    public Pila() {
        elementos = (E[]) new Object[5];
        cima = -1; // indica pila vacía
    }

    /**
     * Inserta un elemento en la cima de la pila.
     * @param elemento elemento a apilar
     */
    public void apilar(E elemento) {
        if (cima == elementos.length - 1) {
            System.out.println("No se puede apilar: la pila está llena.");
        } else {
            elementos[++cima] = elemento;
        }
    }

    /**
     * Elimina el elemento situado en la cima de la pila.
     */
    public void desapilar() {
        if (cima == -1) {
            System.out.println("No se puede desapilar: la pila está vacía.");
        } else {
            elementos[cima--] = null;
        }
    }

    /**
     * Devuelve el elemento situado en la cima.
     * @return elemento en la cima o null si está vacía
     */
    public E cima() {
        if (cima == -1) {
            System.out.println("La pila está vacía.");
            return null;
        }
        return elementos[cima];
    }
}
