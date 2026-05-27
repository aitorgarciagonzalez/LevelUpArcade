package Ej1;

public class MainPareja {

    public static void main(String[] args) {

        Pareja<Integer> p1 = new Pareja<>(10, 20);
        Pareja<String> p2 = new Pareja<>("Hola", "Adiós");
        Pareja<Double> p3 = new Pareja<>(3.14, 2.71);

        System.out.println("Antes de intercambiar:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        p1.intercambiar();
        p2.intercambiar();
        p3.intercambiar();

        System.out.println("\nDespués de intercambiar:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}
