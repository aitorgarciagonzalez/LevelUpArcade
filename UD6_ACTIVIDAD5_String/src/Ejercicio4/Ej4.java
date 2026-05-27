package Ejercicio4;

public class Ej4 {
	public static boolean capicua(String cadena) {
	    String invertida = "";

	    for (int i = cadena.length() - 1; i >= 0; i--) {
	        invertida += cadena.charAt(i);
	    }

	    return cadena.equals(invertida);
	}
}
