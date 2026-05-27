package Ej1;

public class Estudiante {

    private String dni;
    private String nombre;
    private CicloFormativo cicloFormativo;

    public Estudiante(String dni, String nombre, CicloFormativo cicloFormativo) {
        this.dni = dni;
        this.nombre = nombre;
        this.cicloFormativo = cicloFormativo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public CicloFormativo getCicloFormativo() {
        return cicloFormativo;
    }

    public void setCicloFormativo(CicloFormativo cicloFormativo) {
        this.cicloFormativo = cicloFormativo;
    }

    @Override
    public String toString() {
        return "Estudiante{dni='" + dni + "', nombre='" + nombre +
                "', ciclo=" + cicloFormativo + "}";
    }
}
