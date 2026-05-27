package Ej1;
public class Mascota {
    private String nombre;
    private TipoMascota tipo;
    private int edad;
    // Constructor con todos los atributos
    public Mascota(String nombre, TipoMascota tipo, int edad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
    }
    // Constructor con nombre y tipo (edad = 0)
    public Mascota(String nombre, TipoMascota tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = 0;
    }
    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public TipoMascota getTipo() { return tipo; }
    public void setTipo(TipoMascota tipo) { this.tipo = tipo; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    // Método cumplirAnios
    public void cumplirAnios() {
        this.edad++;
    }
    // Método mostrarInfo
    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre +
                           " | Tipo: " + tipo +
                           " | Edad: " + edad);
    }
}
