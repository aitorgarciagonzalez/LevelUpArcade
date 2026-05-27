package ejercicio2;

public class Usuario {
	private int DNI;
	private String Nombre;
	private String Apellido;
	private int numeroIncidencias;
	
	public Usuario(int dNI, String nombre, String apellido, int numeroIncidencias) {
		super();
		DNI = dNI;
		Nombre = nombre;
		Apellido = apellido;
		this.numeroIncidencias = numeroIncidencias;
	}

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int dNI) {
		DNI = dNI;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public int getNumeroIncidencias() {
		return numeroIncidencias;
	}

	public void setNumeroIncidencias(int numeroIncidencias) {
		this.numeroIncidencias = numeroIncidencias;
	}

	@Override
	public String toString() {
		return "Usuario [DNI=" + DNI + ", Nombre=" + Nombre + ", Apellido=" + Apellido + ", numeroIncidencias="
				+ numeroIncidencias + "]";
	}
	
	
	
	
}
