package Ej3;

public class Casa extends Vivienda {

    private double parcela;
    private boolean piscina;

    public Casa(TipoVivienda tipo, int habitaciones, double metros, double precio,
                String ciudad, String barrio, double parcela, boolean piscina) {

        super(tipo, habitaciones, metros, precio, ciudad, barrio);
        this.parcela = parcela;
        this.piscina = piscina;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Parcela: " + parcela +
               ", Piscina: " + piscina;
    }

	public boolean isPiscina() {
		// TODO Auto-generated method stub
		return false;
	}
}
