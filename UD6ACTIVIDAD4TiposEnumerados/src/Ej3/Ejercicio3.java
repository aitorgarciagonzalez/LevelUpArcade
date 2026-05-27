package Ej3;
import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Mostrar todas las bebidas
        System.out.println("Listado de bebidas:");
        for (Bebida b : Bebida.values()) {
            System.out.println(b.getNombre() + " - " + b.getPrecio() + "€ - " + b.getTamano() + " ml");
        }

        // Pedir bebida
        System.out.print("Introduce una bebida (CAFE, TE, ZUMO): ");
        String entrada = sc.nextLine().toUpperCase();

        try {
            Bebida b = Bebida.valueOf(entrada);

            System.out.println("Información de la bebida:");
            System.out.println("Nombre: " + b.getNombre());
            System.out.println("Precio: " + b.getPrecio() + "€");
            System.out.println("Tamaño: " + b.getTamano() + " ml");

            if (b.getTamano() > 300) {
                System.out.println("La bebida es grande.");
            } else {
                System.out.println("La bebida es pequeña.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Bebida no válida.");
        }
    }
}
