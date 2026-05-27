package controller;

import dao.UsuarioDAO;
import dao.LogDAO;
import model.Usuario;
import model.Log;

import java.sql.Connection;
import java.time.LocalDateTime;

/**
 * Controlador encargado de gestionar la autenticación
 * y las operaciones relacionadas con los usuarios.
 */
public class UsuarioController {

    private UsuarioDAO usuarioDAO;
    private LogDAO logDAO;

    /**
     * Constructor que inicializa los DAOs.
     */
    public UsuarioController(Connection conn) {
        this.logDAO = new LogDAO(conn);
    }

    /**
     * Realiza el proceso de login y registra el acceso si es correcto.
     * @param username nombre de usuario
     * @param passwordHash contraseña encriptada
     * @return Usuario si las credenciales son correctas, null si no
     * @throws Exception 
     */
    public Usuario login(String username, String passwordHash) throws Exception {
        Usuario u = usuarioDAO.login(username, passwordHash);

        if (u != null) {
            logDAO.registrar(new Log(
                    0,
                    u.getIdUsuario(),
                    LocalDateTime.now(),
                    "LOGIN",
                    "Inicio de sesión correcto"
            ));
        }

        return u;
    }
}
