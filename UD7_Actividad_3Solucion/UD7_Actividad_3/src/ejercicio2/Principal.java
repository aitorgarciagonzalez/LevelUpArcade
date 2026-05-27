package ejercicio2;

public class Principal {

	public static void main(String[] args) {

		Esfera esfera1 = new Esfera(TipoColor.AZUL, 7);
		Esfera esfera2 = new Esfera(TipoColor.MORADO, 15);
		Esfera esfera3 = new Esfera(TipoColor.BLANCO, 25);

		Prisma prisma1 = new Prisma(TipoColor.ROJO, 12, 6);
		Prisma prisma2 = new Prisma(TipoColor.VERDE, 8, 10);
		Prisma prisma3 = new Prisma(TipoColor.AMARILLO, 14, 3);

		Cuerpo figuras[] = { esfera1, esfera2, esfera3, prisma1, prisma2, prisma3 };

		for (Cuerpo e : figuras) {
			e.calcularSuperficie();
			e.calcularVolumen();
		}

		System.out.println("TODAS LOS CUERPOS");
		System.out.println("===================");
		for (Cuerpo e : figuras) {
			System.out.println(e);
		}

		System.out.println("ESFERAS");
		System.out.println("=======");

		for (Cuerpo e : figuras) {
			if (e instanceof Esfera) {
				Esfera esfera = (Esfera) e;
				System.out.println("Color de Esfera: " + esfera.color + ", Radio de esfera: " + esfera.getRadio());
			}
		}

	}
}
