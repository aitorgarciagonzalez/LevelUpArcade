package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexión con la base de datos MySQL.
 * Utiliza el patrón Singleton implícito mediante un método estático.
 */
public class DBConnection {

    private static final String URL = "jdbc:mysql://192.168.1.153:3306/levelup_arcade?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "campusfp";

    /**
     * Devuelve una conexión activa con la base de datos.
     * @return Connection objeto de conexión
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}


