package Ejercicio1;

public class Ej1 {
	public static int cuentaVocales(String cadena) {
	    int contador = 0;
	    cadena = cadena.toLowerCase(); // Para simplificar

	    for (int i = 0; i < cadena.length(); i++) {
	        char c = cadena.charAt(i);
	        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
	            contador++;
	        }
	    }
	    return contador;
	}

}
