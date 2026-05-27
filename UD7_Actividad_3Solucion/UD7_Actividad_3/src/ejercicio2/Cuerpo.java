package ejercicio2;

public abstract class Cuerpo {
	protected float superficie;
	protected float volumen;
	protected TipoColor color;

	public Cuerpo(TipoColor color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "Superficie: " + this.superficie + " Volumen:" + this.volumen + ", Color=" + this.color;
	}

	// Métodos abstractos
	public abstract void calcularSuperficie();
	public abstract void calcularVolumen();
}
