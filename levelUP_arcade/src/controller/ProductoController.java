package controller;

import dao.ProductoDAO;
import dao.impl.ProductoDAOImpl;
import model.Producto;
import view.ProductoView;

import java.util.List;

public class ProductoController {

    private final ProductoDAO dao;
    private final ProductoView view;

    public ProductoController() {
        this.dao = new ProductoDAOImpl();
        this.view = new ProductoView();
    }

    public void gestionarProductos() {
        boolean volver = false;

        while (!volver) {
            int opcion = view.mostrarMenu();

            try {
                switch (opcion) {

                    case 1: // LISTAR
                        List<Producto> lista = dao.findAll();
                        view.mostrarLista(lista);
                        break;

                    case 2: // CREAR
                        Producto nuevo = view.pedirDatosNuevo();
                        dao.insert(nuevo);
                        System.out.println("Producto creado correctamente.");
                        break;

                    case 3: // MODIFICAR
                        int idMod = view.pedirId();
                        Producto mod = view.pedirDatosNuevo();
                        mod.setId(idMod);
                        dao.update(mod);
                        System.out.println("Producto modificado.");
                        break;

                    case 4: // ELIMINAR
                        int idDel = view.pedirId();
                        dao.delete(idDel);
                        System.out.println("Producto eliminado.");
                        break;

                    case 5:
                        volver = true;
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
