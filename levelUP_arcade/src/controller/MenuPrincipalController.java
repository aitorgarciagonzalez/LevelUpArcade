package controller;

import java.io.IOException;

import model.Usuario;
import service.LlmService;
import view.MenuPrincipalView;
import view.UtilidadesView;

public class MenuPrincipalController {

    private MenuPrincipalView view;
    private LlmService llm;

    // Controladores del sistema
    private ProductoController productoController;
    private ClienteController clienteController;
    private CategoriaController categoriaController;
    private ProveedorController proveedorController;

    private Usuario usuario;

    public MenuPrincipalController(Usuario usuario) {
        this.usuario = usuario;
        this.view = new MenuPrincipalView();
        this.llm = new LlmService();

        this.productoController = new ProductoController();
        this.clienteController = new ClienteController();
        this.categoriaController = new CategoriaController();
        this.proveedorController = new ProveedorController();
    }


    public void iniciar() throws IOException {
        boolean salir = false;

        while (!salir) {

            view.mostrarMenu();
            int opcion = view.leerOpcion();

            switch (opcion) {

                case 1:
                    // Gestión de productos
                    productoController.gestionarProductos();
                    break;

                case 2:
                    // Gestión de clientes
                    clienteController.gestionarClientes();
                    break;

                case 3:
                    // Listar categorías
                    categoriaController.listarCategorias();
                    break;

                case 4:
                    // Listar proveedores
                    proveedorController.listarProveedores();
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    salir = true;
                    break;

                case 6:
                    // IA: descripción de producto
                    String nombre = UtilidadesView.pedirTexto("Nombre del producto: ");
                    String descripcion = llm.enviarPrompt(
                            "Genera una descripción profesional para el producto: " + nombre
                    );
                    System.out.println("\nDescripción generada por IA:");
                    System.out.println(descripcion);
                    break;

                case 7:
                    // IA: sugerir categoría
                    String datos = UtilidadesView.pedirTexto("Introduce características del producto: ");
                    String categoria = llm.enviarPrompt(
                            "Sugiere una categoría adecuada para este producto: " + datos
                    );
                    System.out.println("\nCategoría sugerida por IA:");
                    System.out.println(categoria);
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
