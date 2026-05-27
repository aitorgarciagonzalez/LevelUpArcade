package Ejercicio4;
import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        boolean ordenado = true;

        for (int i = 0; i < v.length; i++) {
            System.out.print("Introduce número: ");
            v[i] = sc.nextInt();
        }

        for (int i = 0; i < v.length - 1; i++) {
            if (v[i] > v[i + 1]) {
                ordenado = false;
                break;
            }
        }

        if (ordenado)
            System.out.println("El vector está ordenado.");
        else
            System.out.println("El vector NO está ordenado.");
    }
}
