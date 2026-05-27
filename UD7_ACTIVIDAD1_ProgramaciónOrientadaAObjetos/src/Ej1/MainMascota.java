package Ej1;
public class MainMascota {
    public static void main(String[] args) {

        Mascota m1 = new Mascota("Toby", TipoMascota.PERRO, 3);
        Mascota m2 = new Mascota("Misu", TipoMascota.GATO);

        m1.cumplirAnios();
        m2.cumplirAnios();

        m1.mostrarInfo();
        m2.mostrarInfo();
    }
}
