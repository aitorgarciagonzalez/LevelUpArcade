package Ejercicio4;

public class Ej4 {

    public static int contar(int num, int[] vector) {
        int contador = 0;
        for (int v : vector) {
            if (v == num) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        int[] datos = {1, 2, 3, 2, 4, 2};
        System.out.println(contar(2, datos)); // 3
    }
}
