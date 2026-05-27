package Ej2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numVentas = 0;
        double total = 0;

        // Pedir número de ventas
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print("Introduce el número de ventas: ");
                numVentas = sc.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número entero.");
                sc.nextLine();
            }
        }

        // Pedir cada venta
        for (int i = 1; i <= numVentas; i++) {
            boolean correcta = false;

            while (!correcta) {
                try {
                    System.out.print("Introduce el importe de la venta " + i + ": ");
                    double importe = sc.nextDouble();

                    validarImporte(importe); // Puede lanzar VentaException

                    total += importe;
                    correcta = true;

                } catch (InputMismatchException e) {
                    System.out.println("Error: Debes introducir un número válido.");
                    sc.nextLine();
                } catch (VentaException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }

        System.out.println("Total de ventas: " + total);
        sc.close();
    }

    // Método que valida el importe y declara throws
    public static void validarImporte(double importe) throws VentaException {
        if (importe < 10 || importe > 100) {
            throw new VentaException("El importe debe estar entre 10€ y 100€.");
        }
    }
}

