package Ej1;

import java.util.HashMap;

public class DiccionarioHashMap {
    public static void main(String[] args) {

        HashMap<String, String> diccionario = new HashMap<>();

        // Añadir palabras
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("coche", "car");
        diccionario.put("libro", "book");

        // Métodos importantes
        System.out.println("Traducción de 'gato': " + diccionario.get("gato"));
        System.out.println("¿Existe la clave 'perro'? " + diccionario.containsKey("perro"));
        System.out.println("¿Existe el valor 'car'? " + diccionario.containsValue("car"));

        diccionario.remove("coche");

        // Mostrar contenido
        System.out.println("\nContenido del HashMap:");
        System.out.println(diccionario);
    }
}

