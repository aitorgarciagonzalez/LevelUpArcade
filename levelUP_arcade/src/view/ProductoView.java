package view;

import model.Producto;
import java.util.List;
import java.util.Scanner;

public class ProductoView {

    private static final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n===== GESTIÓN DE PRODUCTOS =====");
        System.out.println("1. Listar productos");
        System.out.println("2. Crear producto");
        System.out.println("3. Modificar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Volver");
        System.out.print("Seleccione una opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public void mostrarLista(List<Producto> productos) {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public Producto pedirDatosNuevo() {
        Producto p = new Producto();

        System.out.print("Nombre: ");
        p.setNombre(sc.nextLine());

        System.out.print("Precio: ");
        p.setPrecio(Double.parseDouble(sc.nextLine()));
        
        System.out.print("Stock: ");
        p.setStock(Integer.parseInt(sc.nextLine()));

        System.out.print("ID Categoría: ");
        p.setIdCategoria(Integer.parseInt(sc.nextLine()));

        System.out.print("ID Proveedor: ");
        p.setIdProveedor(Integer.parseInt(sc.nextLine()));

        return p;
    }

    public int pedirId() {
        System.out.print("ID del producto: ");
        return Integer.parseInt(sc.nextLine());
    }
}
