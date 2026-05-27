package ejercicio1;

public class PruebaCitas {
	public static void main(String[] arg ) {
		
		Utilidades util = new Utilidades ();
		ConsultasCita consulta = new ConsultasCita();
		
		consulta.insertarCita(util.leerTexto("paciente"),
								util.leerTexto("medico"),
								util.leerTexto("especialidad"),
								util.leerEntero("Duracion en minutos"));
		System.out.println("los datos se han introducido corectamente");
	}
	
	
}
