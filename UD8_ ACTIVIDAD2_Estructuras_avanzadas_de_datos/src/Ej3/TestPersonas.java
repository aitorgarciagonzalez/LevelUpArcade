package Ej3;

import java.util.TreeSet;

public class TestPersonas {
    public static void main(String[] args) {

        TreeSet<Persona> personas = new TreeSet<>();

        personas.add(new Persona("Ana", "García", 30));
        personas.add(new Persona("Luis", "Martín", 25));
        personas.add(new Persona("Carlos", "García", 40));
        personas.add(new Persona("Marta", "Alonso", 22));

        System.out.println("Personas ordenadas:");
        for (Persona p : personas) {
            System.out.println(p);
        }
    }
}

