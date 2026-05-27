package Ej1;

import java.util.TreeMap;

public class DiccionarioTreeMap {
    public static void main(String[] args) {

        TreeMap<String, String> diccionario = new TreeMap<>();

        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("coche", "car");
        diccionario.put("libro", "book");

        System.out.println("Contenido del TreeMap:");
        System.out.println(diccionario);
    }
}

