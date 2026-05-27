package Ej2;

/**
 * Clase que representa a un empleado asalariado.
 * Hereda de Empleado e implementa EmpleadoInterfaz.
 */
public class EmpleadoAsalariado extends Empleado {

    /** Salario base del empleado. */
    private double salarioBase;

    /** Bonificación adicional. */
    private double bonificacion;

    /**
     * Constructor del empleado asalariado.
     * @param nombre nombre del empleado.
     * @param dni DNI del empleado.
     * @param salarioBase salario base.
     * @param bonificacion bonificación adicional.
     */
    public EmpleadoAsalariado(String nombre, String dni, double salarioBase, double bonificacion) {
        super(nombre, dni);
        this.salarioBase = salarioBase;
        this.bonificacion = bonificacion;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonificacion;
    }

    @Override
    public String obtenerSalario() {
        return "Salario total: " + calcularSalario() + " €";
    }

    @Override
    public String toString() {
        return super.toString() +
               " [Asalariado, Base=" + salarioBase +
               ", Bonificación=" + bonificacion + "]";
    }
}

