package Ej1;

import java.sql.*;
import java.util.ArrayList;

public class ConsultasProducto {

    private Connection conexion;

    public ConsultasProducto() {
        try {
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost/gestion_productos", "root", ""
            );
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    // INSERTAR PRODUCTO
    public boolean insertarProducto(Producto p) {
        String sql = "INSERT INTO producto (nombre, descripcion, precio, categoria) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getCategoria());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando: " + e.getMessage());
            return false;
        }
    }

    // OBTENER PRODUCTOS POR CATEGORÍA
    public ArrayList<Producto> obtenerPorCategoria(String categoria) {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE categoria = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, categoria);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio"),
                    rs.getString("categoria")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error consultando: " + e.getMessage());
        }

        return lista;
    }

    // ELIMINAR PRODUCTO POR ID
    public boolean eliminarProducto(int id) {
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
}

