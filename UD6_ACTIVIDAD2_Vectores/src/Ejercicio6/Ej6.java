package Ejercicio6;
import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] div3 = new int[10];
        int contador = 0;
        int total = 0;
        int num;

        System.out.println("Introduce números (0 para terminar):");

        do {
            num = sc.nextInt();
            if (num != 0) total++;

            if (num != 0 && num % 3 == 0 && contador < 10) {
                div3[contador] = num;
                contador++;
            }

        } while (num != 0);

        System.out.println("Números introducidos: " + total);
        System.out.println("Números divisibles entre 3: " + contador);

        for (int i = 0; i < contador; i++) {
            System.out.print(div3[i] + " ");
        }
    }
}
