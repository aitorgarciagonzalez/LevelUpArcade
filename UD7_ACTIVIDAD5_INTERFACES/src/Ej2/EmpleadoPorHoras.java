package Ej2;

/**
 * Clase que representa a un empleado que cobra por horas.
 */
public class EmpleadoPorHoras extends Empleado {

    /** Precio por hora trabajada. */
    private double salarioPorHora;

    /** Número de horas trabajadas. */
    private int horasTrabajadas;

    /**
     * Constructor del empleado por horas.
     * @param nombre nombre del empleado.
     * @param dni DNI del empleado.
     * @param salarioPorHora salario por hora.
     * @param horasTrabajadas horas trabajadas.
     */
    public EmpleadoPorHoras(String nombre, String dni, double salarioPorHora, int horasTrabajadas) {
        super(nombre, dni);
        this.salarioPorHora = salarioPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario() {
        return salarioPorHora * horasTrabajadas;
    }

    @Override
    public String obtenerSalario() {
        return "Salario total: " + calcularSalario() + " €";
    }

    @Override
    public String toString() {
        return super.toString() +
               " [Por Horas, PrecioHora=" + salarioPorHora +
               ", Horas=" + horasTrabajadas + "]";
    }
}

