package Ej1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ConsultasProducto consultas = new ConsultasProducto();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- MENÚ PRODUCTOS ---");
            System.out.println("1. Insertar producto");
            System.out.println("2. Mostrar productos por categoría");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Descripción: ");
                    String descripcion = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Categoría: ");
                    String categoria = sc.nextLine();

                    Producto p = new Producto(nombre, descripcion, precio, categoria);

                    if (consultas.insertarProducto(p))
                        System.out.println("Producto insertado correctamente.");
                    else
                        System.out.println("Error al insertar.");
                    break;

                case 2:
                    System.out.print("Introduce categoría: ");
                    String cat = sc.nextLine();

                    for (Producto prod : consultas.obtenerPorCategoria(cat)) {
                        System.out.println(prod);
                    }
                    break;

                case 3:
                    System.out.print("ID del producto a eliminar: ");
                    int id = sc.nextInt();

                    if (consultas.eliminarProducto(id))
                        System.out.println("Producto eliminado.");
                    else
                        System.out.println("No se pudo eliminar.");
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}

