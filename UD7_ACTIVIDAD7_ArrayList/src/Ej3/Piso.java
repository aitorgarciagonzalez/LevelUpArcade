package Ej3;

public class Piso extends Vivienda {

    private boolean exterior;

    public Piso(TipoVivienda tipo, int habitaciones, double metros, double precio,
                String ciudad, String barrio, boolean exterior) {

        super(tipo, habitaciones, metros, precio, ciudad, barrio);
        this.exterior = exterior;
    }

    // Comisión especial
    @Override
    public double comision() {
        if (metros > 100) {
            return precio * 0.035;
        }
        return super.comision();
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Exterior: " + exterior;
    }
}
