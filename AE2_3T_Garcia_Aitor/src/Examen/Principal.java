package Examen;

public class Principal {
	public static void main(String[] args) {
		Concierto concierto1 = new Concierto("XBuyer", 3500, 3500, "A","XMadrid", 15.00);
		Concierto concierto2 = new Concierto("XBuyer", 3500, 1500, "B","XBarcelona", 35.00);

		Conferencia conferencia1 = new Conferencia("A","Pladur", 10.00, "Denis Tutulan", 1.00, 200);
		Conferencia conferencia2 = new Conferencia("B","Programcion", 35.00, "Don Javier Osado", 5.00, 20000);

		GestorEventos gestoreventos = new GestorEventos();
		gestoreventos.addEvento(concierto1);
		gestoreventos.addEvento(concierto2);
		
		gestoreventos.addEvento(conferencia1);
		gestoreventos.addEvento(conferencia2);
		
		System.out.println("MOSTRAR TODOS LOS EVENTOS");
		gestoreventos.mostrarEvento();
		
		
	}
}