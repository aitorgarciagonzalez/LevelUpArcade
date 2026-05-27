import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Dimela la temperatura que hay:");
		int temp = scan.nextInt();
		
		if (temp < -30 || temp > 50 ) { 
			System.out.println("Temperatura invalida");
		}else if (temp > 25) {
			System.out.println("Hace calor");
		}else if (temp < 10) {
			System.out.println("Hace frio");
		}else {
			System.out.println("Temperatura agradable");
		}
		
	}
}
