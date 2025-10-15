package model;
import java.util.ArrayList;
import java.time.LocalDate;

public class Factura {
    protected int numero;
    protected LocalDate fecha;
    protected double total;
    protected Cliente cliente;
    protected ArrayList<DetalleFactura> listaDetallesFactura;

    public Factura(int numero, LocalDate fecha,Cliente cliente){
        this.numero= numero;
        this.fecha=fecha;
        this.cliente=cliente;
        this.listaDetallesFactura= new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<DetalleFactura> getListaDetallesFactura() {
        return listaDetallesFactura;
    }

    public void setListaDetallesFactura(ArrayList<DetalleFactura> listaDetallesFactura) {
        this.listaDetallesFactura = listaDetallesFactura;
    }
    public void agregarDetalle(Producto producto,int cantidad){
        DetalleFactura detalle= new DetalleFactura(producto, cantidad);
        listaDetallesFactura.add(detalle);
    }
    public double calcularTotal() {
        double subtotal = 0.0;

        for (DetalleFactura detalle : listaDetallesFactura) {
            subtotal += detalle.calcularSubTotal();
        }
        double descuento = cliente.calcularDescuento(subtotal);
        total = subtotal - descuento;

        return total;
    }
    public void mostrarFactura() {
        System.out.println("======================================");
        System.out.println("Factura N°: " + numero);
        System.out.println("Fecha: " + fecha);
        System.out.println(cliente);
        System.out.println("--------------------------------------");
        System.out.println("DETALLES:");
        for (DetalleFactura detalle : listaDetallesFactura) {
            System.out.println(detalle);
        }
        System.out.println("--------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("======================================");
    }
}

