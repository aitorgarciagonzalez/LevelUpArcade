package model;

import java.time.LocalDateTime;

/**
 * Representa un registro de actividad del sistema.
 * Cada acción realizada por un usuario queda registrada aquí.
 */
public class Log {

    private int idLog;              // Identificador único
    private int idUsuario;          // Usuario que realizó la acción
    private LocalDateTime fecha;    // Fecha y hora del evento
    private String accion;          // Acción realizada
    private String detalle;         // Información adicional

    public Log() {}

    public Log(int idLog, int idUsuario, LocalDateTime fecha, String accion, String detalle) {
        this.idLog = idLog;
        this.idUsuario = idUsuario;
        this.fecha = fecha;
        this.accion = accion;
        this.detalle = detalle;
    }

    public int getIdLog() { return idLog; }
    public void setIdIdLog(int idLog) { this.idLog = idLog; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }

    @Override
    public String toString() {
        return fecha + " - " + accion;
    }
}