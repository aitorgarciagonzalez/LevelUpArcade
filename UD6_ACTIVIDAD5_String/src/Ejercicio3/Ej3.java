package Ejercicio3;

public class Ej3 {
	public static String cortarCadena(String origen, int posini, int posfin) {
	    String parte1 = origen.substring(0, posini);
	    String parte2 = origen.substring(posfin + 1);
	    return parte1 + parte2;
	}
}
