package ejercicio2;

public class IncidenciasHardware extends Incidencia {
	protected TipoDispositivo tipo;
	
	public IncidenciasHardware(int id, Usuario usuario, String descripcion, boolean resuelta, TipoDispositivo tipo) {
		super(id, usuario, descripcion, resuelta);
		this.tipo = tipo;
	}

}
