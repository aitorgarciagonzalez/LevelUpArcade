package Ejercicio5;

public class Ej5 {
	public static String borrarUltimos(String palabra, int num) {
	    if (num > palabra.length()) {
	        num = palabra.length();
	    }

	    String inicio = palabra.substring(0, palabra.length() - num);
	    String espacios = "";

	    for (int i = 0; i < num; i++) {
	        espacios += " ";
	    }

	    return inicio + espacios;
	}
}
