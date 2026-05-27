package ejercicio2;

public class Esfera extends Cuerpo {
	
	public float radio;

	public Esfera(TipoColor color, float radio) {
		super(color);
		this.radio = radio;
	}

	@Override
	public String toString() {
		return super.toString() + "Radio: " + this.radio;
	}

	public float getRadio() {
		return radio;
	}

	public void setRadio(float radio) {
		this.radio = radio;
	}

	@Override
	public void calcularSuperficie() {
		this.superficie = (float) (4 * Math.PI * Math.pow(this.radio, 2));
	}

	@Override
	public void calcularVolumen() {
		this.volumen = (float) ((4 / 3) * Math.PI * Math.pow(this.radio, 3));
	}
}
