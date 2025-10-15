package model;
import java.time.*;
import javax. swing.*;
public class ProductoAlimenticio extends Producto{
    protected LocalDate fechaV;

    public ProductoAlimenticio(String codigo, String nombre, double precioUnitario, LocalDate fechaV){
        super(codigo,nombre,precioUnitario);
        this.fechaV = fechaV;
    }
    public LocalDate getFechaV() {
        return fechaV;
    }
    public void setFechaV(LocalDate fechaV) {
        this.fechaV = fechaV;
    }
    @Override
    public String descripcion() {
        return "Producto Alimenticio: " + nombre +
                "  Código: " + codigo +
                "  Precio: $" + precioUnitario +
                "  Fecha de vencimiento: " + fechaV;
    }
}
