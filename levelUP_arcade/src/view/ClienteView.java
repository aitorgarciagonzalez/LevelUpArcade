package view;

import model.Cliente;
import java.util.List;
import java.util.Scanner;

public class ClienteView {

    private static final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n===== GESTIÓN DE CLIENTES =====");
        System.out.println("1. Listar clientes");
        System.out.println("2. Crear cliente");
        System.out.println("3. Modificar cliente");
        System.out.println("4. Eliminar cliente");
        System.out.println("5. Volver");
        System.out.print("Seleccione una opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public void mostrarLista(List<Cliente> clientes) {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    public Cliente pedirDatosNuevo() {
        Cliente c = new Cliente();

        System.out.print("Nombre: ");
        c.setNombre(sc.nextLine());

        System.out.print("Email: ");
        c.setEmail(sc.nextLine());

        System.out.print("Teléfono: ");
        c.setTelefono(sc.nextLine());

        return c;
    }

    public int pedirId() {
        System.out.print("ID del cliente: ");
        return Integer.parseInt(sc.nextLine());
    }
}
