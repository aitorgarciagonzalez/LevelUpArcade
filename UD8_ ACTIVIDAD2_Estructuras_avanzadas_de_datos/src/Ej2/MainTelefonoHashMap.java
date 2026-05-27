package Ej2;

import java.util.HashMap;
import java.util.Scanner;

public class MainTelefonoHashMap {

    public static void main(String[] args) {

        // HashMap donde la clave es el modelo y el valor es el objeto Telefono
        HashMap<String, Telefono> telefonos = new HashMap<>();

        // Añadimos los teléfonos
        telefonos.put("iPhone 15 Pro Max", new Telefono("iPhone 15 Pro Max", "Iphone", 1399.0));
        telefonos.put("iPhone 15", new Telefono("iPhone 15", "Iphone", 1199.0));
        telefonos.put("Xiaomi 13 Pro", new Telefono("Xiaomi 13 Pro", "Xiaomi", 699.0));
        telefonos.put("Oppo Find X6 Lite", new Telefono("Oppo Find X6 Lite", "Oppo", 499.0));

        // Mostrar todos los productos
        System.out.println("=== TODOS LOS PRODUCTOS ===");
        for (Telefono t : telefonos.values()) {
            System.out.println(t);
        }
 
        // Mostrar solo los Iphone
        System.out.println("\n=== PRODUCTOS DE LA MARCA IPHONE ===");
        for (Telefono t : telefonos.values()) {
            if (t.getMarca().equalsIgnoreCase("Iphone")) {
                System.out.println(t);
            }
        }

        // Pedir precio máximo
        Scanner sc = new Scanner(System.in);
        System.out.print("\nIntroduce un precio máximo: ");
        double precioMax = sc.nextDouble();

        // Mostrar productos más baratos que el precio introducido
        System.out.println("\n=== PRODUCTOS CON PRECIO INFERIOR A " + precioMax + " ===");
        for (Telefono t : telefonos.values()) {
            if (t.getPrecio() < precioMax) {
                System.out.println(t);
            }
        }
    }
}

