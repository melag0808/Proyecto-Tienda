package model;
import java.util.ArrayList;
public abstract class Producto {
    protected String codigo;
    protected String nombre;
    protected double precioUnitario;
    protected ArrayList<Factura> listaFacturas;

    public Producto(String codigo, String nombre, double precioUnitario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.listaFacturas = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(ArrayList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }
    public abstract String descripcion();

    @Override
    public String toString() {
        return "Producto:" +
                " codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio unitario=" + precioUnitario +
                '.';
    }
}
