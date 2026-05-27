package Ej3;

public enum Bebida {
    CAFE("Café", 1.20, 150),
    TE("Té", 1.00, 200),
    ZUMO("Zumo", 1.80, 330);

    private String nombre;
    private double precio;
    private int tamano;

    Bebida(String nombre, double precio, int tamano) {
        this.nombre = nombre;
        this.precio = precio;
        this.tamano = tamano;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getTamano() { return tamano; }
}
