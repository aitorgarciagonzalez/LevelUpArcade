package Ej1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean correcto = false;

        while (!correcto) {
            try {
                System.out.print("Introduce el primer número entero: ");
                int num1 = sc.nextInt();

                System.out.print("Introduce el segundo número entero: ");
                int num2 = sc.nextInt();

                int resultado = num1 / num2;
                System.out.println("Resultado de la división: " + resultado);

                correcto = true; // Si llega aquí, la división fue correcta

            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número entero.");
                sc.nextLine(); // Limpia el buffer
            } catch (ArithmeticException e) {
                System.out.println("Error: No se puede dividir entre cero.");
            }
        }

        sc.close();
    }
}

