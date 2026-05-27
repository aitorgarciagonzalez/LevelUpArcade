package Ej3;

import java.util.ArrayList;

public class Inmobiliaria {

    private ArrayList<Vivienda> lista;

    public Inmobiliaria() {
        lista = new ArrayList<>();
    }

    // Añadir vivienda
    public void añadirVivienda(Vivienda v) {
        lista.add(v);
    }

    // Mostrar todas las viviendas
    public void mostrarViviendas() {
        for (Vivienda v : lista) {
            System.out.println(v);
        }
    }

    // Contar pisos
    public int contarPisos() {
        int contador = 0;
        for (Vivienda v : lista) {
            if (v instanceof Piso) {
                contador++;
            }
        }
        return contador;
    }

    // Sumar comisiones (usa el método comisión() de cada clase)
    public double sumaComisiones() {
        double total = 0;
        for (Vivienda v : lista) {
            total += v.comision();
        }
        return total;
    }

    // Contar casas con piscina
    public int casasConPiscina() {
        int contador = 0;
        for (Vivienda v : lista) {
            if (v instanceof Casa) {
                Casa c = (Casa) v;
                if (c.isPiscina()) {
                    contador++;
                }
            }
        }
        return contador;
    }
}

