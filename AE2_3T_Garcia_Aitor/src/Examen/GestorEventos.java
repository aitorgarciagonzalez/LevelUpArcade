package Examen;

import java.util.HashMap;

public class GestorEventos {
	HashMap<String, Evento> hash = new HashMap<>();
	
	public void addEvento(Evento evento) {
		if (!hash.containsKey(evento.getCodigo())) {
			hash.put(evento.getCodigo(), evento);
		} else {
			System.out.println("Error: evento ya registrado");
		}
	}
	
	public void mostrarEvento() {
		for (Evento e: hash.values()) {
			e.toString();
		}
	}
	
	public double calcularIngresosTotales() {
		double total = 0;
		for (Evento e: hash.values()) {
			total += e.calcularIngresos();
		}
		return total;
	}
	
	public int contarConciertos() {
		int contador = 0;
		for (Evento e: hash.values()) {
			if (e instanceof Concierto ) {
				contador ++;
			}
		}
		return contador;
		
	}
	
	public double mediaDuracionConferencia() {
		double total = 0;
		int contador = 0;
		for (Evento e: hash.values()) {
			if (e instanceof Concierto ) {
				total += ((Conferencia) e).getDuracion();
				contador ++;
				
			}
			}
		return total / contador;
	}

}
