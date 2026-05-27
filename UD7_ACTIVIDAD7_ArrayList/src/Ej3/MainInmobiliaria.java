package Ej3;

public class MainInmobiliaria {

    public static void main(String[] args) {

        Inmobiliaria inmo = new Inmobiliaria();

        // Viviendas de ejemplo (usando tus constructores de UD7)
        inmo.añadirVivienda(new Piso(
                TipoVivienda.PISO, 3, 90, 150000, "Madrid", "Centro", true));

        inmo.añadirVivienda(new Piso(
                TipoVivienda.PISO, 4, 120, 200000, "Alcalá", "Ensanche", false));

        inmo.añadirVivienda(new Casa(
                TipoVivienda.CASA, 5, 180, 350000, "Madrid", "Salamanca", 250, true));

        inmo.añadirVivienda(new Casa(
                TipoVivienda.CASA, 4, 150, 280000, "Alcalá", "Chorrillo", 180, false));

        System.out.println("=== TODAS LAS VIVIENDAS ===");
        inmo.mostrarViviendas();

        System.out.println("\nNúmero total de pisos: " + inmo.contarPisos());
        System.out.println("Suma total de comisiones: " + inmo.sumaComisiones());
        System.out.println("Casas con piscina: " + inmo.casasConPiscina());
    }
}

