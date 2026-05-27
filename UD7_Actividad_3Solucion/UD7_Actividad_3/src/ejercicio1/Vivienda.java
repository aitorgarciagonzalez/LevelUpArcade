package ejercicio1;

public class Vivienda {

	protected TipoVivienda tipovivienda;
	protected int num_habitaciones;
	protected double metros_cuadrados;
	protected double precio;
	protected String ciudad;
	protected String barrio;

	public Vivienda(TipoVivienda tipovivienda, int num_habitaciones, double metros_cuadrados, double precio,
			String ciudad, String barrio) {
		this.tipovivienda = tipovivienda;
		this.num_habitaciones = num_habitaciones;
		this.metros_cuadrados = metros_cuadrados;
		this.precio = precio;
		this.ciudad = ciudad;
		this.barrio = barrio;
	}

	public Vivienda() {
		this.tipovivienda = TipoVivienda.CASA;
		this.num_habitaciones = 0;
		this.metros_cuadrados = 100;
		this.precio = 100000;
		this.ciudad = "Alcalá de Henares";
		this.barrio = "El Val";
	}

	public TipoVivienda getTipovivienda() {
		return tipovivienda;
	}

	public void setTipovivienda(TipoVivienda tipovivienda) {
		this.tipovivienda = tipovivienda;
	}

	public double comision() {
		return this.precio * 0.3;
	}

	@Override
	public String toString() {
		return "Tipo de Vivienda: " + this.tipovivienda + ", Número de Habitaciones: " + this.num_habitaciones
				+ ", Metros Cuadrados: " + this.metros_cuadrados + " , Precio: " + this.precio + "€, Ciudad: "
				+ this.ciudad + ", Barrio: " + this.barrio + " Comisión: " + comision() + "€ .";
	}
}
