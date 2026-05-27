package ejercicio2;

public class Prisma extends Cuerpo {
	
	public float ladoBase;
	public float altura;

	public Prisma(TipoColor color, float ladoBase, float altura) {
		super(color);
		this.ladoBase = ladoBase;
		this.altura = altura;
	}

	@Override
	public String toString() {
	return super.toString()+" Base: "+ this.ladoBase +" Altura: "+ this.altura;
	}

	public float getLadoBase() {
		return ladoBase;
	}

	public void setLadoBase(float ladoBase) {
		this.ladoBase = ladoBase;
	}

	public float getAltura() {
		return altura;
	}

	public void setAltura(float altura) {
		this.altura = altura;
	}

	@Override
	public void calcularSuperficie() {
		this.superficie = (float) (4 * ladoBase * altura + 2 * (ladoBase * ladoBase));
	}

	@Override
	public void calcularVolumen() {
		this.volumen = (float) ((ladoBase * ladoBase) * altura);
	}
}
