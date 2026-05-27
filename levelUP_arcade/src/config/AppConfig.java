package config;

/**
 * Clase que contiene constantes globales utilizadas en la aplicación.
 * Facilita la modificación de valores sin tocar el código principal.
 */
public class AppConfig {

    /** Nombre de la aplicación */
    public static final String APP_NAME = "LevelUp Arcade Manager";

    /** Versión del sistema */
    public static final String VERSION = "1.0";

    /** Activar o desactivar mensajes de depuración */
    public static final boolean DEBUG = true;

    /**
     * Muestra información básica del sistema.
     */
    public static void mostrarInfo() {
        System.out.println(APP_NAME + " - v" + VERSION);
    }
}
