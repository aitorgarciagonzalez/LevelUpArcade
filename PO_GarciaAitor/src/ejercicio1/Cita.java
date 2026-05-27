package ejercicio1;

public class Cita {
	private int id;
	private String Paciente;
	private String Medico;
	private String Especialidad;
	private int duracionMinutos;
	
	public Cita(int id, String paciente, String medico, String especialidad, int duracionMinutos) {
		super();
		this.id = id;
		Paciente = paciente;
		Medico = medico;
		Especialidad = especialidad;
		this.duracionMinutos = duracionMinutos;
	}

	public Cita(String paciente, String medico, String especialidad, int duracionMinutos) {
		super();
		Paciente = paciente;
		Medico = medico;
		Especialidad = especialidad;
		this.duracionMinutos = duracionMinutos;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPaciente() {
		return Paciente;
	}

	public void setPaciente(String paciente) {
		Paciente = paciente;
	}

	public String getMedico() {
		return Medico;
	}

	public void setMedico(String medico) {
		Medico = medico;
	}

	public String getEspecialidad() {
		return Especialidad;
	}

	public void setEspecialidad(String especialidad) {
		Especialidad = especialidad;
	}

	public int getDuracionMinutos() {
		return duracionMinutos;
	}

	public void setDuracionMinutos(int duracionMinutos) {
		this.duracionMinutos = duracionMinutos;
	}

	@Override
	public String toString() {
		return "Cita [id=" + id + ", Paciente=" + Paciente + ", Medico=" + Medico + ", Especialidad=" + Especialidad
				+ ", duracionMinutos=" + duracionMinutos + "]";
	}
	
	

}
