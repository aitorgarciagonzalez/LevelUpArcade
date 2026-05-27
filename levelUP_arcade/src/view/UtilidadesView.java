package view;

import java.util.Scanner;

/**
 * Clase auxiliar para entradas seguras y reutilizables.
 */
public class UtilidadesView {

    private static Scanner sc = new Scanner(System.in);

    /**
     * Solicita un número entero al usuario.
     * @param mensaje mensaje a mostrar
     * @return número entero introducido
     */
    public static int pedirEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(sc.nextLine());
    }

    /**
     * Solicita un texto al usuario.
     * @param mensaje mensaje a mostrar
     * @return texto introducido
     */
    public static String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }
}
