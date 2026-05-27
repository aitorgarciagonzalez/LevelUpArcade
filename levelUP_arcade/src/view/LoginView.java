package view;

import java.util.Scanner;

public class LoginView {

    private static final Scanner sc = new Scanner(System.in);

    public String pedirUsuario() {
        System.out.print("Usuario: ");
        return sc.nextLine();
    }

    public String pedirPassword() {
        System.out.print("Contraseña: ");
        return sc.nextLine();
    }
}
