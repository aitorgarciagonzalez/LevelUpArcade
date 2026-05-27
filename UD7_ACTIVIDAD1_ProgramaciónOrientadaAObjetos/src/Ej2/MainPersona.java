package Ej2;

public class MainPersona {
    public static void main(String[] args) {

        Persona p1 = new Persona("Aitor", 20, 'H', 70, 1.75);
        Persona p2 = new Persona("Lucía", 17, 'M');
        Persona p3 = new Persona("Osado", 18, 'M', 1, 3.00);

        Persona[] personas = {p1, p2, p3};

        for (Persona p : personas) {
            System.out.println(p);
            System.out.println("IMC: " + p.calcularIMC());
            System.out.println("Mayor de edad: " + p.esMayorDeEdad());
            System.out.println("----------------------");
        }
    }
}
