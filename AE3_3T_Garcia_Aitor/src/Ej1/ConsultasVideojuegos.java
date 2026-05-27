package Ej1;

import java.sql.*;
import java.util.ArrayList;

public class ConsultasVideojuegos {

    private Connection conexion;

    public ConsultasVideojuegos() {
        try {
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost/AE3_AGG", "root", "campusfp"
            );
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    // INSERTAR VIDEOJUEGOS
    public boolean insertarVideojuego(Videojuegos v) {
        String sql = "INSERT INTO videojuego (nombre, descripcion, precio, categoria) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, v.getTitulo());
            ps.setString(2, v.getPlataforma());
            ps.setDouble(3, v.getStock());
            ps.setDouble(4, v.getPrecio());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando: " + e.getMessage());
            return false;
        }
    }

    // OBTENER VIDEOJUEGOS POR PLATAFORMA
    public ArrayList<Videojuegos> obtenerPorPlatarforma(String plataforma) {
        ArrayList<Videojuegos> lista = new ArrayList<>();
        String sql = "SELECT * FROM videojuego WHERE plataforma = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, plataforma);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
            	Videojuegos p = new Videojuegos(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("plataforma"),
                    rs.getDouble("stock"),
                    rs.getDouble("precio")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error consultando: " + e.getMessage());
        }

        return lista;
    }

    // ELIMINAR VIDEOJUEGO POR ID
    public boolean eliminarVideojuego(int id) {
        String sql = "DELETE FROM producto WHERE id = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminando: " + e.getMessage());
            return false;
        }
    }
    //CALCULAR INVENTARIO
    public double calcularTotalInventario() {
    	double total = 0;
    	
	    	try {
	    		String consulta = "SELECT precio, stock FROM Videojuegos";
	    	    PreparedStatement ps = conexion.prepareStatement(consulta);
	    	    ResultSet rs = ps.executeQuery();
	    	    while(rs.next()) {
	    	    	int stock = rs.getInt("stock");
	    	    	double precio = rs.getInt("precio");
	    	    	total = precio * stock;
	    	    }
	    	}catch(Exception ex) {
	    		ex.printStackTrace();
	    	}
	    	return total;  
    }
} 

   








