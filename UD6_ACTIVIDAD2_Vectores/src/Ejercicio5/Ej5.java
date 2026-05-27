package Ejercicio5;
import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] tabla1 = new int[10];
        int[] tabla2 = new int[10];
        int contador = 0;

        System.out.println("Introduce 10 valores:");
        for (int i = 0; i < tabla1.length; i++) {
            tabla1[i] = sc.nextInt();
            if (tabla1[i] % 2 == 0) {
                tabla2[contador] = tabla1[i];
                contador++;
            }
        }

        System.out.println("Números pares introducidos: " + contador);
        for (int i = 0; i < contador; i++) {
            System.out.print(tabla2[i] + " ");
        }
    }
}
