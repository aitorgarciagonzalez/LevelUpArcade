package AE1;

public class Hospital {
	private String nombre;
	private String direccion;
	private String ciudad;
	private int numeroCamas;

	public Hospital(String nombre, String direccion, String ciudad, int numeroCamas) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
		this.ciudad = ciudad;
		if (validarNumeroCamas(numeroCamas)) {
			this.numeroCamas = numeroCamas;
		}else {
		this.numeroCamas = 10;
		}
	}
	
	private boolean validarNumeroCamas(int num) {
		if (num >=0) {
			return true;
		}else {
			return false;
		}
	}
	
	public String toString() {
		return  "nombre=" + nombre +
				"ciudad=" + ciudad +
				"direccion=" + direccion +
				"numeroCamas=" + numeroCamas +
				"}";
	}




}

