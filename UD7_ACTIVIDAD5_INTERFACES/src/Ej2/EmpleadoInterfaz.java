package Ej2;

/**
 * Interfaz que define métodos relacionados con el salario de un empleado.
 */
public interface EmpleadoInterfaz {

    /**
     * Calcula el salario del empleado.
     * @return salario en formato numérico.
     */
    double calcularSalario();

    /**
     * Devuelve el salario en formato texto.
     * @return salario como cadena.
     */
    String obtenerSalario();
}
