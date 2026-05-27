package Ejercicio1;
public class Ej1 {

    public static void mostrarTablaMultiplicar(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    public static void main(String[] args) {
        mostrarTablaMultiplicar(5);
    }
}