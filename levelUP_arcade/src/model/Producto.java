package model;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int idCategoria;
    private int idProveedor;
    private int stock;

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public int getIdProveedor() { return idProveedor; }
    public void setIdProveedor(int idProveedor) { this.idProveedor = idProveedor; }

    @Override
    public String toString() {
        return "Producto { id=" + id + ", nombre='" + nombre + "', precio=" + precio +
                ", idCategoria=" + idCategoria + ", idProveedor=" + idProveedor + " }";
    }
}
