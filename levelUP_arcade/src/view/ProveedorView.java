package view;

import model.Proveedor;
import java.util.List;

public class ProveedorView {

    public void mostrarLista(List<Proveedor> proveedores) {
        System.out.println("\n--- LISTA DE PROVEEDORES ---");
        for (Proveedor p : proveedores) {
            System.out.println(p);
        }
    }
}

