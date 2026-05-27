package Ej2;

public class Persona {

    private String nombre = "";
    private int edad = 0;
    private char sexo = 'H';
    private double peso = 0;
    private double altura = 0;

    // Constructor con todos los atributos
    public Persona(String nombre, int edad, char sexo, double peso, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = comprobarSexo(sexo);
        this.peso = peso;
        this.altura = altura;
    }

    // Constructor con nombre, edad y sexo
    public Persona(String nombre, int edad, char sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = comprobarSexo(sexo);
    }

    // Constructor por defecto
    public Persona() {}

    // Método privado para validar sexo
    private char comprobarSexo(char sexo) {
        if (sexo == 'H' || sexo == 'M') {
            return sexo;
        }
        return 'H';
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public char getSexo() { return sexo; }
    public void setSexo(char sexo) { this.sexo = comprobarSexo(sexo); }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    // Calcular IMC
    public int calcularIMC() {
        if (altura == 0) return 0; // evitar división por cero

        double imc = peso / (altura * altura);

        if (imc < 20) return -1;
        if (imc <= 25) return 0;
        return 1;
    }

    // Mayoría de edad
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    // toString
    @Override
    public String toString() {
        return "Persona: " + nombre +
               " | Edad: " + edad +
               " | Sexo: " + sexo +
               " | Peso: " + peso +
               " | Altura: " + altura;
    }
}
