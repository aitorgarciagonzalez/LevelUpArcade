package dao.impl;

import dao.ProveedorDAO;
import dao.DBConnection;
import model.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAOImpl implements ProveedorDAO {

    @Override
    public List<Proveedor> findAll() throws Exception {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedores"; // AJUSTA TU TABLA

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setTelefono(rs.getString("telefono"));
                lista.add(p);
            }
        }
        return lista;
    }
}
