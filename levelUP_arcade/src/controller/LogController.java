package controller;

import dao.LogDAO;
import model.Log;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Controlador encargado de gestionar el registro de actividad
 * del sistema.
 */
public class LogController {

    private LogDAO logDAO;

    /**
     * Constructor que inicializa el DAO.
     */
    public LogController(Connection conn) {
        this.logDAO = new LogDAO(conn);
    }

    /**
     * Registra un evento en el sistema.
     * @param log objeto Log con la información del evento
     * @throws SQLException si ocurre un error SQL
     */
    public void registrar(Log log) throws SQLException {
        logDAO.registrar(log);
    }
}
