package Ej2;

import java.time.LocalDate;

public class MainEj2 {

    public static void main(String[] args) {

        Cliente c1 = new Cliente("111A", "Aitor");
        Cliente c2 = new Cliente("222B", "Lucía");
        Cliente c3 = new Cliente("333C", "Marcos");

        Factura f1 = new Factura(300, LocalDate.of(2024, 1, 10), c1);
        Factura f2 = new Factura(750, LocalDate.of(2024, 2, 5), c2);
        Factura f3 = new Factura(1200, LocalDate.of(2024, 3, 1), c3);

        Factura[] vector = { f1, f2, f3 };

        System.out.println("=== TODAS LAS FACTURAS ===");
        for (Factura f : vector) {
            System.out.println(f);
        }

        System.out.println("\n=== FACTURAS > 500€ ===");
        for (Factura f : vector) {
            if (f.getImporte() > 500) {
                System.out.println(f);
            }
        }
    }
}