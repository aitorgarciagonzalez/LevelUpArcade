package Ej1;

import java.util.LinkedHashMap;

public class DiccionarioLinkedHashMap {
    public static void main(String[] args) {

        LinkedHashMap<String, String> diccionario = new LinkedHashMap<>();

        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("coche", "car");
        diccionario.put("libro", "book");

        System.out.println("Contenido del LinkedHashMap:");
        System.out.println(diccionario);
    }
}
