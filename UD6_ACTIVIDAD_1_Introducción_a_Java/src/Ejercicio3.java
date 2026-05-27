import java.util.Scanner;

public class Ejercicio3 {
	 public static void main(String[] args) {
	        Scanner scan = new Scanner(System.in);

	        int minutos;
	        int total = 0;
	        int dias = 0;

	        System.out.println("Registro de minutos jugados (introduce un número negativo para terminar)");

	        while (true) {
	            System.out.print("Minutos: ");
	            minutos = scan.n
	        }

	        System.out.println("Total: " + total);

	        if (dias > 0) {
	            double media = (double) total / dias;
	            System.out.printf("Media: %.2f\n", media);
	        } else {
	            System.out.println("Media: 0.00");
	        }
	        	scan.close();
	 }
	
}
