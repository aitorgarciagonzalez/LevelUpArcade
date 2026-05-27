package Ejercicio3;

import java.util.Scanner;

public class Ej3 {

    public static double volumenCilindro(double R, double L) {
        return Math.PI * R * R * L;
    }

    public static double superficieCilindro(double R, double L) {
        return 2 * Math.PI * R * L + 2 * Math.PI * R * R;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Radio: ");
        double R = sc.nextDouble();

        System.out.print("Altura: ");
        double L = sc.nextDouble();

        System.out.println("Volumen = " + volumenCilindro(R, L));
        System.out.println("Superficie = " + superficieCilindro(R, L));
    }
}
