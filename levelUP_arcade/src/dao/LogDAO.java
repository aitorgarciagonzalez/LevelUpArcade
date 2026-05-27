package dao;

import model.Log;
import java.sql.*;
import java.time.LocalDateTime;

/**
 * DAO encargado de registrar las acciones realizadas por los usuarios.
 */
public class LogDAO {

    private Connection conn;

    public LogDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Inserta un nuevo registro de actividad en la base de datos.
     * @param log objeto Log con la información del evento
     * @throws SQLException si ocurre un error SQL
     */
    public void registrar(Log log) throws SQLException {
        String sql = "INSERT INTO log (id_usuario, fecha, accion, detalle) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, log.getIdUsuario());
        stmt.setTimestamp(2, Timestamp.valueOf(log.getFecha()));
        stmt.setString(3, log.getAccion());
        stmt.setString(4, log.getDetalle());
        stmt.executeUpdate();
    }
}
