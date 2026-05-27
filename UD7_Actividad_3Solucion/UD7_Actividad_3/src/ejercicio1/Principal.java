package ejercicio1;

public class Principal {

	public static void main(String[] args) {

		Piso piso1 = new Piso(TipoVivienda.PISO, 1, 60, 70000, "Galicia", "Lugo", false);
		Piso piso2 = new Piso(TipoVivienda.ATICO, 3, 110, 180000, "Valencia", "Gandía", true);
		Piso piso3 = new Piso(TipoVivienda.PISO, 5, 140, 250000, "País Vasco", "Bilbao", true);

		Casa casa1 = new Casa(TipoVivienda.CASA, 4, 220, 275000, "Asturias", "Oviedo", 120, true);
		Casa casa2 = new Casa(TipoVivienda.CHALET, 6, 400, 520000, "Cataluña", "Girona", 300, true);
		Casa casa3 = new Casa(TipoVivienda.DUPLEX, 3, 180, 210000, "Murcia", "Cartagena", 90, false);

		Vivienda viviendas[] = { piso1, piso2, piso3, casa1, casa2, casa3 };

		System.out.println("TODAS LAS VIVIENDAS");
		System.out.println("===================");
		for (Vivienda e : viviendas) {
			System.out.println(e);
		}

		System.out.println("VIENDAS DE TIPO PISO");
		System.out.println("====================");
		for (Vivienda e : viviendas) {
			if (e.getTipovivienda() == TipoVivienda.PISO) {
				System.out.println(e);
			}
		}
	}
}