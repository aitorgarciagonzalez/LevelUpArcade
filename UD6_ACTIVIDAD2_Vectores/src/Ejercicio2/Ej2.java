package Ejercicio2;
import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce un número: ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Posiciones pares:");
        for (int i = 0; i < numeros.length; i += 2) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println("\nPosiciones impares:");
        for (int i = 1; i < numeros.length; i += 2) {
            System.out.print(numeros[i] + " ");
        }
    }
}