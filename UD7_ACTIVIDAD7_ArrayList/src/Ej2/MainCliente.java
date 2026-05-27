package Ej2;

import java.util.ArrayList;
import java.util.Scanner;

public class MainCliente {

    public static void main(String[] args) {

        ArrayList<Cliente> clientes = new ArrayList<>();

        clientes.add(new Cliente("Ana", 25, new Direccion("Calle Mayor", "Madrid", "28013")));
        clientes.add(new Cliente("Luis", 30, new Direccion("Av. Europa", "Alcalá de Henares", "28801")));
        clientes.add(new Cliente("Marta", 22, new Direccion("Calle Sol", "Madrid", "28010")));

        System.out.println("=== TODOS LOS CLIENTES ===");
        for (Cliente c : clientes) {
            System.out.println(c);
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("\nIntroduce una ciudad: ");
        String ciudad = sc.nextLine();

        System.out.println("\n=== CLIENTES DE " + ciudad + " ===");
        for (Cliente c : clientes) {
            if (c.getDireccion().getCiudad().equalsIgnoreCase(ciudad)) {
                System.out.println(c);
            }
        }
    }
}

