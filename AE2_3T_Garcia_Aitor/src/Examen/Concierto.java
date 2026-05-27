package Examen;

public class Concierto extends Evento{
	 private String artista;
	 private int aforo;
	 private int entradasVendidas;
	 public Concierto(String artista, int aforo, int entradasVendidas, String codigo, String nombre, double precioEntrada) {
		super(codigo, nombre, precioEntrada);
		this.artista = artista;
		this.aforo = aforo;
		if (entradasVendidas >= aforo) {
			this.entradasVendidas = aforo;
		} else {
			this.entradasVendidas = entradasVendidas;	
		}
	 }
	 public String getArtista() {
		 return artista;
	 }
	 public void setArtista(String artista) {
		 this.artista = artista;
	 }
	 public int getAforo() {
		 return aforo;
	 }
	 public void setAforo(int aforo) {
		 this.aforo = aforo;
	 }
	 public int getEntradasVendidas() {
		 return entradasVendidas;
	 }
	 public void setEntradasVendidas(int entradasVendidas) {
		 this.entradasVendidas = entradasVendidas;
	 }
	 @Override
	 public String toString() {
		return "Concierto [artista=" + artista + ", aforo=" + aforo + ", entradasVendidas=" + entradasVendidas
				+ ", codigo=" + codigo + ", nombre=" + nombre + ", precioEntrada=" + precioEntrada + "]";
	 }
	 
	 public double calcularIngresos() {
		 return precioEntrada * entradasVendidas;
	 }
	 
}
