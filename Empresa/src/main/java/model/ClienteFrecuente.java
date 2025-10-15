package model;
import javax.swing.*;
import java.time.LocalDate;

public class ClienteFrecuente extends Cliente {
    protected int puntosFidelidad;
    protected double descuento=0.05;

    public ClienteFrecuente(String nombre,String cedula,String direccion, int puntosFidelidad){
        super(nombre,cedula,direccion);
        this.puntosFidelidad=puntosFidelidad;
    }
    public int getPuntosFidelidad() {
        return puntosFidelidad;
    }
    public void setPuntosFidelidad(int puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }
    @Override
    public double calcularDescuento(double total) {
        return descuento * total;
    }

    @Override
    public String toString() {
        return "Cliente Frecuente=" +
                " puntos de Fidelidad=" + puntosFidelidad +
                ", descuento=" + descuento +
                '.';
    }
}
