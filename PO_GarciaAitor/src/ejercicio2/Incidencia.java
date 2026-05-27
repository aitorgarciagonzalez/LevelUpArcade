package ejercicio2;

public class Incidencia {
	 private int id;
	 private Usuario usuario;
	 private String descripcion;
	 private boolean resuelta;
	 private static int cantidadIncidencia = 0;
	 
	 public Incidencia(int id, Usuario usuario, String descripcion, boolean resuelta) {
		super();
		this.id = id;
		this.usuario = usuario;
		this.descripcion = descripcion;
		this.resuelta = false;
	 }

	 public int getId() {
		 return id;
	 }

	 public void setId(int id) {
		 this.id = id;
	 }

	 public Usuario getUsuario() {
		 return usuario;
	 }

	 public void setUsuario(Usuario usuario) {
		 this.usuario = usuario;
	 }

	 public String getDescripcion() {
		 return descripcion;
	 }

	 public void setDescripcion(String descripcion) {
		 this.descripcion = descripcion;
	 }

	 public boolean isResuelta() {
		 return resuelta;
	 }

	 public void setResuelta(boolean resuelta) {
		 this.resuelta = resuelta;
	 }

	 public static int getCantidadIncidencia() {
		 return cantidadIncidencia;
	 }

	 public static void setCantidadIncidencia(int cantidadIncidencia) {
		 Incidencia.cantidadIncidencia = cantidadIncidencia;
	 }
	 
	 
	 
}
