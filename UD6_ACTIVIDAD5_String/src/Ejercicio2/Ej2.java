package Ejercicio2;

public class Ej2 {
	public static String ocultaVocales(String cadena) {
	    String resultado = "";
	    String vocales = "aeiouAEIOU";

	    for (int i = 0; i < cadena.length(); i++) {
	        char c = cadena.charAt(i);
	        if (vocales.indexOf(c) != -1) {
	            resultado += "*";
	        } else {
	            resultado += c;
	        }
	    }
	    return resultado;
	}
}
