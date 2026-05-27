package Ej2;

/**
 * Clase abstracta que representa un empleado genérico.
 * Contiene atributos comunes como nombre y DNI.
 */
public abstract class Empleado implements EmpleadoInterfaz {

    /** Nombre del empleado. */
    protected String nombre;

    /** DNI del empleado. */
    protected String dni;

    /**
     * Constructor del empleado.
     * @param nombre nombre del empleado.
     * @param dni DNI del empleado.
     */
    public Empleado(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    @Override
    public String toString() {
        return "Empleado [Nombre=" + nombre + ", DNI=" + dni + "]";
    }
}

