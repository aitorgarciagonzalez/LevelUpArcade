import java.util.Scanner;

public class Ejercicio2 {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Introduce tu edad:");
		int edad = Integer.parseInt(scan.nextLine());
		System.out.println("¿Tienes invitacion?(S para SI/N para NO)");
		String invi = scan .nextLine();
		if (edad < 18) {
			System.out.println("Eres menor de edad. No puedes entrar.");
		}else if (invi.equals("S")) {
			System.out.println("Puedes entrar. No tienes que pagar.");
		}else {
			System.out.println("Puedes entrar. Tienes que pagar la entrada");
		}
	}
}
