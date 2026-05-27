package Ej4;

import java.util.HashMap;

public class Inmobiliaria {

    private HashMap<String, Vivienda> viviendas = new HashMap<>();

    public void añadirVivienda(Vivienda v) {
        viviendas.put(v.toString(), v);
    }

    public void mostrarViviendas() {
        for (Vivienda v : viviendas.values()) {
            System.out.println(v);
        }
    }

    public int totalPisos() {
        int contador = 0;
        for (Vivienda v : viviendas.values()) {
            if (v.getTipo().equalsIgnoreCase("piso")) {
                contador++;
            }
        }
        return contador;
    }

    public double sumaComisiones() {
        double suma = 0;
        for (Vivienda v : viviendas.values()) {
            suma += v.getComision();
        }
        return suma;
    }

    public int casasConPiscina() {
        int contador = 0;
        for (Vivienda v : viviendas.values()) {
            if (v.getTipo().equalsIgnoreCase("casa") && v.tienePiscina()) {
                contador++;
            }
        }
        return contador;
    }
}

