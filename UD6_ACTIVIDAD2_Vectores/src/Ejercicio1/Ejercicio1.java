package Ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {
	public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce un número: ");
            numeros[i] = scan.nextInt();
        }

        System.out.println("Contenido del vector:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
    }
}



