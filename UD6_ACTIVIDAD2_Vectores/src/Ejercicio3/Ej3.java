package Ejercicio3;

public class Ej3 {
    public static void main(String[] args) {
        int[] v = new int[10];
        int max = 0, min = 501, suma = 0;

        for (int i = 0; i < v.length; i++) {
            v[i] = (int)(Math.random() * 500) + 1;
            suma += v[i];
            if (v[i] > max) max = v[i];
            if (v[i] < min) min = v[i];
        }

        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);
        System.out.println("Media: " + (suma / 10.0));
    }
}
