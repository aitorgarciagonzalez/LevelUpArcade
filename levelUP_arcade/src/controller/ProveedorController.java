package controller;

import dao.ProveedorDAO;
import dao.impl.ProveedorDAOImpl;
import model.Proveedor;
import view.ProveedorView;

import java.util.List;

public class ProveedorController {

    private final ProveedorDAO dao;
    private final ProveedorView view;

    public ProveedorController() {
        this.dao = new ProveedorDAOImpl();
        this.view = new ProveedorView();
    }

    public void listarProveedores() {
        try {
            List<Proveedor> lista = dao.findAll();
            view.mostrarLista(lista);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
