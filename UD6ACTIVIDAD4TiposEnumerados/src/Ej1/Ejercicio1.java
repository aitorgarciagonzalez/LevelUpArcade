package Ej1;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un color del semáforo (ROJO, AMARILLO, VERDE): ");
        String entrada = sc.nextLine().toUpperCase();

        try {
            ColorSemaforo color = ColorSemaforo.valueOf(entrada);

            switch (color) {
                case VERDE:
                    System.out.println("Puedes pasar");
                    break;
                case AMARILLO:
                    System.out.println("Reduce velocidad");
                    break;
                case ROJO:
                    System.out.println("Detente");
                    break;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Color no válido.");
        }
    }
}