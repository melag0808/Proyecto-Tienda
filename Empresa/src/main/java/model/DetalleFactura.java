package model;

public class DetalleFactura {
    protected Producto producto;
    protected int cantidadComprada;
    protected double subTotal;

    public DetalleFactura(Producto producto, int cantidadComprada) {
        this.producto = producto;
        this.cantidadComprada = cantidadComprada;
        this.subTotal = calcularSubTotal();
    }
    public Producto getProducto() {
        return producto;
    }
    public void setProducto(Producto producto) {
        this.producto = producto;
    }
    public int getCantidadComprada() {
        return cantidadComprada;
    }
    public void setCantidadComprada(int cantidadComprada) {
        this.cantidadComprada = cantidadComprada;
        this.subTotal = calcularSubTotal();
    }
    public double getSubTotal() {
        return subTotal;
    }
    protected double calcularSubTotal() {
        return producto.getPrecioUnitario() * cantidadComprada;
    }

    @Override
    public String toString() {
        return "Detalles de Factura=" +
                " ." + producto +
                ", cantidad Comprada=" + cantidadComprada +
                ", subTotal=" + subTotal +
                '.';
    }
}
