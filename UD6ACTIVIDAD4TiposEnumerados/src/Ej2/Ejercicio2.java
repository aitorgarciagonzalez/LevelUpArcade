package Ej2;
import java.util.Scanner;
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Mostrar todas las estaciones
        System.out.println("Estaciones del año:");
        for (Estacion e : Estacion.values()) {
            System.out.println("- " + e);
        }

        // Pedir dos estaciones
        System.out.print("Introduce la primera estación: ");
        Estacion e1 = Estacion.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Introduce la segunda estación: ");
        Estacion e2 = Estacion.valueOf(sc.nextLine().toUpperCase());

        // Comparar
        if (e1 == e2) {
            System.out.println("Las estaciones son iguales.");
        } else {
            System.out.println("Las estaciones son diferentes.");
        }
    }
}