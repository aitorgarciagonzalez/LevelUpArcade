package Ej1;

import java.util.ArrayList;
import java.util.Scanner;

public class MainTelefono {

    public static void main(String[] args) {

        ArrayList<Telefono> lista = new ArrayList<>();

        // Añadimos los teléfonos
        lista.add(new Telefono("iPhone 15 Pro Max", "Iphone", 1399.0));
        lista.add(new Telefono("iPhone 15", "Iphone", 1199.0));
        lista.add(new Telefono("Xiaomi 13 Pro", "Xiaomi", 699.0));
        lista.add(new Telefono("Oppo Find X6 Lite", "Oppo", 499.0));

        System.out.println("=== TODOS LOS PRODUCTOS ===");
        for (Telefono t : lista) {
            System.out.println(t);
        }

        System.out.println("\n=== PRODUCTOS DE LA MARCA IPHONE ===");
        for (Telefono t : lista) {
            if (t.getMarca().equalsIgnoreCase("Iphone")) {
                System.out.println(t);
            }
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("\nIntroduce un precio máximo: ");
        double precioMax = sc.nextDouble();

        System.out.println("\n=== PRODUCTOS CON PRECIO INFERIOR A " + precioMax + " ===");
        for (Telefono t : lista) {
            if (t.getPrecio() < precioMax) {
                System.out.println(t);
            }
        }
    }
}

