package view;

import java.util.Scanner;

/**
 * Vista principal del sistema. Muestra el menú general
 * y permite seleccionar las distintas opciones del programa.
 */
public class MenuPrincipalView {

    private Scanner sc = new Scanner(System.in);

    /**
     * Muestra el menú principal del sistema.
     */
    public void mostrarMenu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Gestión de Productos");
        System.out.println("2. Gestión de Clientes");
        System.out.println("3. Listar Categorías");
        System.out.println("4. Listar Proveedores");
        System.out.println("5. Salir");

        // -------------------------
        // OPCIONES DE INTELIGENCIA ARTIFICIAL
        // -------------------------
        System.out.println("6. Generar descripción de producto con IA");
        System.out.println("7. Sugerir categoría para producto con IA");

        System.out.print("Seleccione una opción: ");
    }

    /**
     * Lee la opción seleccionada por el usuario.
     * @return número de opción
     */
    public int leerOpcion() {
        return Integer.parseInt(sc.nextLine());
    }
}

