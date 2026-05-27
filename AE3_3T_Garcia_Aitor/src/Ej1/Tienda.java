package Ej1;

import java.util.Scanner;

public class Tienda {

    public static void Tienda (String[] args) {

        ConsultasVideojuegos consultas = new ConsultasVideojuegos();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- MENÚ PRODUCTOS ---");
            System.out.println("1. Insertar videojuego");
            System.out.println("2. Mostrar todos los videojuegos ");
            System.out.println("3. Mostrar videojuegos por plataforma ");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Plataforma: ");
                    String plataforma = sc.nextLine();

                    Videojuegos v = new Videojuegos (titulo, precio, plataforma);

                    if (consultas.insertarVideojuego(v))
                        System.out.println("Producto insertado correctamente.");
                    else
                        System.out.println("Error al insertar.");
                    break;

                case 3:
                    System.out.print("Introduce categoría: ");
                    String pla = sc.nextLine();

                    for (Videojuegos vid : consultas.obtenerVidPlataforma(pla)) {
                        System.out.println(vid);
                    }
                    break;

                case 4:
                    System.out.print("ID del producto a eliminar: ");
                    int id = sc.nextInt();

                    if (consultas.eliminarVideojuego(id))
                        System.out.println("Videojuego eliminado.");
                    else
                        System.out.println("No se pudo eliminar.");
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}

