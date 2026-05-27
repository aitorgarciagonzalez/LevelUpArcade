package ejercicio1;

public class Casa extends Vivienda {
	
	private double parcela;
	private boolean piscina;

	public Casa(TipoVivienda tipovivienda, int num_habitaciones, double metros_cuadrados, double precio, String ciudad,
			String barrio, double parcela, boolean piscina) {
		super(tipovivienda, num_habitaciones, metros_cuadrados, precio, ciudad, barrio);
		this.parcela = parcela;
		this.piscina = piscina;
	}

	@Override
	public String toString() {
		return super.toString() + "Parcela: " + this.parcela + "¿Tiene Piscina?: " + (this.piscina ? "Si" : "No");
	}
}
