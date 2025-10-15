package model;

public  class ProductoElectrodomestico extends Producto {
    protected int garantiaMeses;
    public ProductoElectrodomestico(String codigo, String nombre, double precioU,int garantiaMeses) {
        super(codigo,nombre,precioU);
        this.garantiaMeses = this.garantiaMeses;
    }
    public int getGarantiaMes() {
        return garantiaMeses;
    }
    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }
    @Override
    public String descripcion() {
        return "Producto Electrodomestico: " + nombre +
                "  Código: " + codigo +
                "  Precio: $" + precioUnitario +
                "  Garantia" + garantiaMeses +"meses";
    }
}
