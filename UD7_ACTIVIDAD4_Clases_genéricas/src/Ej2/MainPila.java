package Ej2;

public class MainPila {

    public static void main(String[] args) {

        Pila<String> pilaStrings = new Pila<>();
        Pila<Integer> pilaEnteros = new Pila<>();

        pilaStrings.apilar("A");
        pilaStrings.apilar("B");
        pilaStrings.apilar("C");

        System.out.println("Cima de pilaStrings: " + pilaStrings.cima());

        pilaStrings.desapilar();
        System.out.println("Cima tras desapilar: " + pilaStrings.cima());

        pilaEnteros.apilar(10);
        pilaEnteros.apilar(20);

        System.out.println("Cima de pilaEnteros: " + pilaEnteros.cima());

        pilaEnteros.desapilar();
        System.out.println("Cima tras desapilar: " + pilaEnteros.cima());
    }
}
