package Ej2;

import java.time.LocalDate;

public class Factura {

    private static int contador = 1;
    private int numeroFactura;
    private double importe;
    private LocalDate fecha;
    private Cliente cliente;
    public Factura(double importe, LocalDate fecha, Cliente cliente) {
        this.numeroFactura = contador++;
        this.importe = importe;
        this.fecha = fecha;
        this.cliente = cliente;
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Factura{num=" + numeroFactura + ", importe=" + importe +
                ", fecha=" + fecha + ", cliente=" + cliente + "}";
    }
}
