package Ejercicio6;

public class Ej6 {
	public static boolean esPasswordSegura(String cadena) {

	    if (cadena.length() <= 8) {
	        return false;
	    }

	    boolean mayus = false;
	    boolean minus = false;
	    boolean digito = false;

	    for (int i = 0; i < cadena.length(); i++) {
	        char c = cadena.charAt(i);

	        if (Character.isUpperCase(c)) {
	            mayus = true;
	        } else if (Character.isLowerCase(c)) {
	            minus = true;
	        } else if (Character.isDigit(c)) {
	            digito = true;
	        }

	        // Si ya cumple todo, podemos parar
	        if (mayus && minus && digito) {
	            return true;
	        }
	    }

	    return false;
	}
}
