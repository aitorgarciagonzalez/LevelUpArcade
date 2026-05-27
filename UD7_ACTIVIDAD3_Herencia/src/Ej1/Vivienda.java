package Ej1;

public class Vivienda {

    // Atributos protegidos → accesibles desde las clases hijas
    protected TipoVivienda tipo;
    protected int habitaciones;
    protected double metros;
    protected double precio;
    protected String ciudad;
    protected String barrio;

    // Constructor vacío
    public Vivienda() {
    }

    // Constructor con parámetros
    public Vivienda(TipoVivienda tipo, int habitaciones, double metros, double precio,
                    String ciudad, String barrio) {
        this.tipo = tipo;
        this.habitaciones = habitaciones;
        this.metros = metros;
        this.precio = precio;
        this.ciudad = ciudad;
        this.barrio = barrio;
    }

    // Ejemplo de getter y setter
    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Comisión del 3%
    public double comision() {
        return precio * 0.03;
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo +
               ", Habitaciones: " + habitaciones +
               ", Metros: " + metros +
               ", Precio: " + precio +
               ", Ciudad: " + ciudad +
               ", Barrio: " + barrio +
               ", Comisión: " + comision();
    }
}
