package Ej3;

public class MainCoche {
    public static void main(String[] args) {

        Coche c1 = new Coche("Ford", "Focus", 50);
        Coche c2 = new Coche("Seat", "Ibiza");
        Coche c3 = new Coche("BMW", "X1", 120);

        c1.acelerar(20);
        c2.frenar(10);
        c3.acelerar(30);

        // Aliasing
        Coche alias = c1;
        alias.frenar(40); // afecta también a c1

        c1.mostrarInfo();
        c2.mostrarInfo();
        c3.mostrarInfo();

        System.out.println("Número total de coches: " + Coche.numeroCoches());
    }
}
