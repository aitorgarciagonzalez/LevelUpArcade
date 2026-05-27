package Ej3;

public class Persona implements Comparable<Persona> {
    private String nombre;
    private String apellido;
    private int edad;

    public Persona(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    @Override
    public int compareTo(Persona p) {
        int compApellido = this.apellido.compareToIgnoreCase(p.apellido);
        if (compApellido == 0) {
            return this.nombre.compareToIgnoreCase(p.nombre);
        }
        return compApellido;
    }

    @Override
    public String toString() {
        return apellido + ", " + nombre + " - " + edad + " años";
    }
}

