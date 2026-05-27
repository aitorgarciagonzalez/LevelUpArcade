package dao.impl;

import dao.ProductoDAO;
import dao.DBConnection;
import model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements ProductoDAO {

    @Override
    public List<Producto> findAll() throws Exception {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos"; // AJUSTA TU TABLA

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setIdCategoria(rs.getInt("id_categoria"));
                p.setIdProveedor(rs.getInt("id_proveedor"));
                lista.add(p);
            }
        }
        return lista;
    }

    @Override
    public void insert(Producto p) throws Exception {
        String sql = "INSERT INTO productos (nombre, precio, id_categoria, id_proveedor, stock) VALUES (?, ?, ?, ?, ?)";


        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getIdCategoria());
            ps.setInt(4, p.getIdProveedor());
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Producto p) throws Exception {
        String sql = "UPDATE productos SET nombre=?, precio=?, id_categoria=?, id_proveedor=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getIdCategoria());
            ps.setInt(4, p.getIdProveedor());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM productos WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

