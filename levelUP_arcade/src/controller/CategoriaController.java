package controller;

import dao.CategoriaDAO;
import dao.impl.CategoriaDAOImpl;
import model.Categoria;
import view.CategoriaView;

import java.util.List;

public class CategoriaController {

    private final CategoriaDAO dao;
    private final CategoriaView view;

    public CategoriaController() {
        this.dao = new CategoriaDAOImpl();
        this.view = new CategoriaView();
    }

    public void listarCategorias() {
        try {
            List<Categoria> lista = dao.findAll();
            view.mostrarLista(lista);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
