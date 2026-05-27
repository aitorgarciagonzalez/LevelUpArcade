package Examen;

public abstract class Evento {
	protected String codigo;
	protected String nombre;
	protected double precioEntrada;
	
	
	public Evento(String codigo, String nombre, double precioEntrada) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.precioEntrada = precioEntrada;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecioEntrada() {
		return precioEntrada;
	}
	public void setPrecioEntrada(double precioEntrada) {
		this.precioEntrada = precioEntrada;
	}
	@Override
	public String toString() {
		return "Principal [codigo=" + codigo + ", nombre=" + nombre + ", precioEntrada=" + precioEntrada + "]";
	}

	public abstract double calcularIngresos();
}


