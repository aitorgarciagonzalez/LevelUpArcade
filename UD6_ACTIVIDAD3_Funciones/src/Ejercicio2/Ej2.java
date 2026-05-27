package Ejercicio2;

public class Ej2 {

    public static boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }

    public static void main(String[] args) {
        System.out.println(esDigito('5')); // true
        System.out.println(esDigito('a')); // false
    }
}
