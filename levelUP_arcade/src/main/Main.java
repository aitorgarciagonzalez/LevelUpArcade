package main;

import java.io.IOException;

import controller.LoginController;
import controller.MenuPrincipalController;
import model.Usuario;

public class Main {
    public static void main(String[] args) throws Exception {

        LoginController login = new LoginController();
        Usuario usuario = login.iniciarSesion();

        MenuPrincipalController menu = new MenuPrincipalController(usuario);
        menu.iniciar();
    }
}

