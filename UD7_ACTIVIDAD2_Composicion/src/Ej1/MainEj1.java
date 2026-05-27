package Ej1;

public class MainEj1 {

    public static void main(String[] args) {

        CicloFormativo c1 = new CicloFormativo(Ciclo.DAM, "IES Alonso de Avellaneda");
        CicloFormativo c2 = new CicloFormativo(Ciclo.DAW, "IES Complutense");
        CicloFormativo c3 = new CicloFormativo(Ciclo.DAM, "IES Avellaneda");

        Estudiante e1 = new Estudiante("111A", "Aitor", c1);
        Estudiante e2 = new Estudiante("222B", "Lucía", c2);
        Estudiante e3 = new Estudiante("333C", "Marcos", c3);

        Estudiante[] vector = { e1, e2, e3 };

        System.out.println("=== TODOS LOS ESTUDIANTES ===");
        for (Estudiante e : vector) {
            System.out.println(e);
        }

        System.out.println("\n=== SOLO ESTUDIANTES DE DAM ===");
        for (Estudiante e : vector) {
            if (e.getCicloFormativo().getCiclo() == Ciclo.DAM) {
                System.out.println(e);
            }
        }
    }
}
