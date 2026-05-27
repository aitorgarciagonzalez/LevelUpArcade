package Ej3;

public class MainViviendas {

    public static void main(String[] args) {

        Vivienda[] lista = new Vivienda[4];

        lista[0] = new Piso(TipoVivienda.PISO, 3, 90, 150000, "Madrid", "Centro", true);
        lista[1] = new Piso(TipoVivienda.PISO, 4, 120, 220000, "Madrid", "Salamanca", false);
        lista[2] = new Casa(TipoVivienda.CASA, 5, 200, 350000, "Toledo", "Casco", 500, true);
        lista[3] = new Casa(TipoVivienda.CHALET, 6, 300, 500000, "Guadalajara", "Aguas Vivas", 800, false);

        System.out.println("=== TODAS LAS VIVIENDAS ===");
        for (Vivienda v : lista) {
            System.out.println(v);
        }

        System.out.println("\n=== SOLO PISOS ===");
        for (Vivienda v : lista) {
            if (v instanceof Piso) {
                System.out.println(v);
            }
        }
    }
}
