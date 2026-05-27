package Ej2;

public class MainCuerpos {

    public static void main(String[] args) {

        Cuerpo[] lista = new Cuerpo[3];

        lista[0] = new Esfera(5, Color.ROJO);
        lista[1] = new Prisma(3, 10, Color.AZUL);
        lista[2] = new Esfera(2, Color.AMARILLO);

        // Calcular antes de mostrar
        for (Cuerpo c : lista) {
            c.calcularSuperficie();
            c.calcularVolumen();
        }

        System.out.println("=== TODOS LOS CUERPOS ===");
        for (Cuerpo c : lista) {
            System.out.println(c);
        }

        System.out.println("\n=== SOLO ESFERAS ===");
        for (Cuerpo c : lista) {
            if (c instanceof Esfera) {
                Esfera e = (Esfera) c; // Casting
                System.out.println(e + " → Radio: " + e.getRadio());
            }
        }
    }
}
