package AE1;

public class Doctor {
	public static int numeroDoctores;

	private int idDoctor;
	private String nombre;
	private int edad;
	private TipoEspecialidad especialidad;
	private Hospital hospital;
	
	public Doctor( String nombre, int edad, TipoEspecialidad especialidad, Hospital hospital) {
		super();
		this.idDoctor = numeroDoctores + 1;
		this.nombre = nombre;
		if (validarEdad(edad)) {
			this.edad =edad;		
		}else{
				this.edad = 25;
			}
		
		this.edad = edad;
		this.especialidad = especialidad;
		this.hospital = hospital;
	}
	
	private boolean validarEdad(int num) {
		if (num >=25) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public String toString() {
		return "Doctor [idDoctor=" + idDoctor + ", nombre=" + nombre + ", edad=" + edad + ", especialidad="
				+ especialidad + ", antiguedadMinima="+ especialidad.getAntiguedadMinima() + ", hospital=" + hospital + "]";
	}
	
}
