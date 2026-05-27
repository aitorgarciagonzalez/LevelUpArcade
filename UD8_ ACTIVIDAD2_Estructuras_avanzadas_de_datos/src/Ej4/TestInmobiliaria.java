package Ej4;

public class TestInmobiliaria {
    public static void main(String[] args) {

        Inmobiliaria inm = new Inmobiliaria();

        inm.añadirVivienda(new Vivienda("V001", "casa", 5000, true));
        inm.añadirVivienda(new Vivienda("V002", "piso", 3000, false));
        inm.añadirVivienda(new Vivienda("V003", "casa", 4500, false));
        inm.añadirVivienda(new Vivienda("V004", "piso", 2800, false));

        System.out.println("Todas las viviendas:");
        inm.mostrarViviendas();

        System.out.println("\nTotal pisos: " + inm.totalPisos());
        System.out.println("Suma comisiones: " + inm.sumaComisiones() + "€");
        System.out.println("Casas con piscina: " + inm.casasConPiscina());
    }
}
