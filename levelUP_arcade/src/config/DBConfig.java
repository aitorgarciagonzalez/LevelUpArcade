package config;

/**
 * Clase de configuración que almacena los parámetros necesarios
 * para establecer la conexión con la base de datos MySQL.
 * 
 * Se utiliza desde DBConnection (en el paquete dao).
 */
public class DBConfig {

    /** Dirección del servidor MySQL */
    public static final String HOST = "192.168.1.153";

    /** Puerto por defecto de MySQL */
    public static final int PORT = 3306;

    /** Nombre de la base de datos */
    public static final String DATABASE = "levelup_arcade";

    /** Usuario con permisos sobre la base de datos */
    public static final String USER = "root";

    /** Contraseña del usuario */
    public static final String PASSWORD = "campusfp";

    /**
     * Devuelve la URL JDBC completa para la conexión.
     * @return URL JDBC
     */
    public static String getJdbcUrl() {
        return "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE +
                "?useSSL=false&serverTimezone=UTC";
    }
}
