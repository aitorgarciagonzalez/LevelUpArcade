package ejercicio1;

public class Piso extends Vivienda {
	private boolean exterior;

	public Piso(TipoVivienda tipovivienda, int num_habitaciones, double metros_cuadrados, double precio, String ciudad,
			String barrio, boolean exterior) {
		super(tipovivienda, num_habitaciones, metros_cuadrados, precio, ciudad, barrio);
		this.exterior = exterior;
	}

	@Override
	public double comision() {
		if (this.metros_cuadrados <= 100) {
			return super.comision();
		} else {
			return this.precio * 0.35;
		}
	}

	@Override
	public String toString() {
		return super.toString() + "¿Es exterior?: " + (this.exterior ? "Si" : "No");
	}
}
