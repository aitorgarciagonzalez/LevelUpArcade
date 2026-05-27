package view;

import model.Categoria;
import java.util.List;

public class CategoriaView {

    public void mostrarLista(List<Categoria> categorias) {
        System.out.println("\n--- LISTA DE CATEGORÍAS ---");
        for (Categoria c : categorias) {
            System.out.println(c);
        }
    }
}
