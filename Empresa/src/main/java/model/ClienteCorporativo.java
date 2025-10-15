package model;

public class ClienteCorporativo extends Cliente{
    protected String nit;
    protected double descuentoNegociado;

    public ClienteCorporativo(String nombre,String cedula,String direccion,String nit, double descuentoNegociado){
        super(nombre,cedula,direccion);
        this.nit=nit;
        this.descuentoNegociado=descuentoNegociado;
    }
    public String getNit() {
        return nit;
    }
    public void setNit(String nit) {
        this.nit = nit;
    }
    public double getDescuento() {
        return descuentoNegociado;
    }
    public void setDescuentoNegociado(double descuentoNegociado) {
        this.descuentoNegociado = descuentoNegociado;
    }
    @Override
    public double calcularDescuento(double total){
        return total*(descuentoNegociado/100);
    }

    @Override
    public String toString() {
        return "Cliente Corporativo=" +
                " nit='" + nit + '\'' +
                ", descuento negociado=" + descuentoNegociado +
                '.';
    }
}
