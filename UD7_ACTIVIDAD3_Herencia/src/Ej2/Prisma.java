package Ej2;

public class Prisma extends Cuerpo {

    private float ladoBase;
    private float altura;

    public Prisma(float ladoBase, float altura, Color color) {
        super(color);
        this.ladoBase = ladoBase;
        this.altura = altura;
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
        superficie = 4 * ladoBase * altura + 2 * ladoBase * ladoBase;
    }

    @Override
    public void calcularVolumen() {
        volumen = ladoBase * ladoBase * altura;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Lado base: " + ladoBase +
               ", Altura: " + altura;
    }
}
