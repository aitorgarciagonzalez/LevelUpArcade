package controller;

import dao.ClienteDAO;
import dao.impl.ClienteDAOImpl;
import model.Cliente;
import view.ClienteView;

import java.util.List;

public class ClienteController {

    private final ClienteDAO dao;
    private final ClienteView view;

    public ClienteController() {
        this.dao = (ClienteDAO) new ClienteDAOImpl();
        this.view = new ClienteView();
    }

    public void gestionarClientes() {
        boolean volver = false;

        while (!volver) {
            int opcion = view.mostrarMenu();

            try {
                switch (opcion) {

                    case 1: // LISTAR
                        List<Cliente> lista = dao.findAll();
                        view.mostrarLista(lista);
                        break;

                    case 2: // CREAR
                        Cliente nuevo = view.pedirDatosNuevo();
                        dao.insert(nuevo);
                        System.out.println("Cliente creado correctamente.");
                        break;

                    case 3: // MODIFICAR
                        int idMod = view.pedirId();
                        Cliente mod = view.pedirDatosNuevo();
                        mod.setId(idMod);
                        dao.update(mod);
                        System.out.println("Cliente modificado.");
                        break;

                    case 4: // ELIMINAR
                        int idDel = view.pedirId();
                        dao.delete(idDel);
                        System.out.println("Cliente eliminado.");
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
