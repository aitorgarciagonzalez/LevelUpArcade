package Examen;

public class Conferencia extends Evento{
	private String ponente;
	private double duracion;
	private int numeroAsistentes;
	public Conferencia(String codigo, String nombre, double precioEntrada, String ponente, double duracion,
			int numeroAsistentes) {
		super(codigo, nombre, precioEntrada);
		this.ponente = ponente;
		this.duracion = duracion;
		this.numeroAsistentes = numeroAsistentes;
	}
	public String getPonente() {
		return ponente;
	}
	public void setPonente(String ponente) {
		this.ponente = ponente;
	}
	public double getDuracion() {
		return duracion;
	}
	public void setDuracion(double duracion) {
		this.duracion = duracion;
	}
	public int getNumeroAsistentes() {
		return numeroAsistentes;
	}
	public void setNumeroAsistentes(int numeroAsistentes) {
		this.numeroAsistentes = numeroAsistentes;
	}
	@Override
	public String toString() {
		return "Conferencia [ponente=" + ponente + ", duracion=" + duracion + ", numeroAsistentes=" + numeroAsistentes
				+ "]";
	}
	
	public double calcularIngresos() {
		return precioEntrada * numeroAsistentes;
	}
}
