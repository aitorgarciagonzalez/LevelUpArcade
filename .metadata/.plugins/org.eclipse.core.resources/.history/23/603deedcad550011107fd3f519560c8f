package config;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Clase de utilidades de seguridad.
 * Incluye métodos para encriptar contraseñas mediante SHA-256.
 */
public class SecurityConfig {

    /**
     * Genera un hash SHA-256 a partir de un texto.
     * @param texto texto a encriptar
     * @return hash en formato hexadecimal
     */
    public static String sha256(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(texto.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al generar hash SHA-256", e);
        }
    }
}
