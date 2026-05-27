package Ej1;

public class Videojuegos {
	
	private int id;
    private String titulo;
    private String plataforma;
    private double stock;
    private double precio;
	
    public Videojuegos(int id, String titulo, String plataforma, double stock, double precio) {

		this.id = id;
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.stock = stock;
		this.precio = precio;
	}

	public Videojuegos(String titulo, String plataforma, double stock, double precio) {
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.stock = stock;
		this.precio = precio;
	}

	public Videojuegos(String titulo2, double precio2, String plataforma2) {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}

	public double getStock() {
		return stock;
	}

	public void setStock(double stock) {
		this.stock = stock;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return ""
				+ "Videojuegos [id=" + id + ", titulo=" + titulo + ", plataforma=" + plataforma + ", stock=" + stock
				+ ", precio=" + precio + "]";
	}
    
    
    
}
