package dao.impl;

import dao.DBConnection;
import dao.UsuarioDAO;
import model.Usuario;

import java.sql.*;

public class UsuarioDAOImpl implements UsuarioDAO {

    @Override
    public Usuario login(String username, String passwordHash) throws Exception {

    	String sql = "SELECT * FROM usuarios WHERE username=? AND password=?";


        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setRol(rs.getString("rol"));
                return u;
            }
        }

        return null;
    }
}
