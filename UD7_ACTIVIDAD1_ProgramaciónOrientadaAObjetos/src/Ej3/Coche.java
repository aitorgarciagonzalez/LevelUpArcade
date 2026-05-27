package Ej3;

import java.util.Random;

public class Coche {

    private String marca;
    private String modelo;
    private double velocidad;
    private String matricula;

    private static int numeroCoches = 0;

    // Constructor completo
    public Coche(String marca, String modelo, double velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
        this.matricula = generarMatricula();
        numeroCoches++;
    }

    // Constructor con marca y modelo
    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
        this.matricula = generarMatricula();
        numeroCoches++;
    }

    // Getters y setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getVelocidad() { return velocidad; }
    public void setVelocidad(double velocidad) { this.velocidad = velocidad; }

    // Acelerar
    public void acelerar(double incremento) {
        velocidad += incremento;
    }

    // Frenar
    public void frenar(double decremento) {
        velocidad -= decremento;
        if (velocidad < 0) velocidad = 0;
    }

    // Mostrar info
    public void mostrarInfo() {
        System.out.println("Coche: " + marca + " " + modelo +
                           " | Velocidad: " + velocidad +
                           " | Matrícula: " + matricula);
    }

    // Método estático
    public static int numeroCoches() {
        return numeroCoches;
    }
    // Generar matrícula
    	private String generarMatricula() {
    		Random rnd = new Random();
    		String matricula = "";
    		
    		for (int i = 0; i < 4; i++) {
    			matricula += rnd.nextInt(10);
    		}
    		
    		for (int i = 0; i < 3; i++) {
    			matricula += (char) ('A' + rnd.nextInt(26));
    		}

    		return matricula;
    }
}
