package controller;

import dao.UsuarioDAO;
import dao.impl.UsuarioDAOImpl;
import model.Usuario;
import security.PasswordUtils;
import view.LoginView;

public class LoginController {

    private UsuarioDAO usuarioDAO;
    private LoginView view;

    public LoginController() {
        this.usuarioDAO = new UsuarioDAOImpl();
        this.view = new LoginView();
    }

    public Usuario iniciarSesion() {

        while (true) {
            String user = view.pedirUsuario();
            String pass = view.pedirPassword();

            

            try {
                Usuario u = usuarioDAO.login(user, pass);

                if (u != null) {
                    System.out.println("\nBienvenido, " + u.getUsername());
                    return u;
                } else {
                    System.out.println("Credenciales incorrectas.\n");
                }

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
	