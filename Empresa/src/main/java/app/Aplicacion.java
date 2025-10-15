package app;
import model.*;
import java.time.LocalDate;
import java.util.ArrayList;
public class Aplicacion {
    public static void main(String[] args){
        Empresa empresa= new Empresa("Comercializadora UQ", "301999999-0", "carrera 15#12N, Armenia ");

        ClienteFrecuente cliente1 = new ClienteFrecuente("Ana Gómez", "12345", "Armenia", 120);
        ClienteCorporativo cliente2 = new ClienteCorporativo("Inversiones ABC", "98765", "Bogotá", "800900100", 10);

        empresa.ingresarCliente(cliente1);
        empresa.ingresarCliente(cliente2);

        ProductoAlimenticio pan= new ProductoAlimenticio("A1","pan",2500.0,LocalDate.of(2030,1,5));
        ProductoAlimenticio leche= new ProductoAlimenticio("A2","leche",2000.0,LocalDate.of(2026,8,4));
        ProductoElectrodomestico microondas= new ProductoElectrodomestico("E1","microondas",300000.0,24);
        ProductoElectrodomestico freidora= new ProductoElectrodomestico("E2","freidora",300000.0,24);

        empresa.ingresarProducto(pan);
        empresa.ingresarProducto(leche);
        empresa.ingresarProducto(microondas);
        empresa.ingresarProducto(freidora);

        ArrayList<DetalleFactura> detalle1= new ArrayList<>();
        detalle1.add(new DetalleFactura(pan,1));
        detalle1.add(new DetalleFactura(leche,3));

        ArrayList<DetalleFactura> detalle2= new ArrayList<>();
        detalle2.add(new DetalleFactura(microondas,1));
        detalle2.add(new DetalleFactura(freidora,1));

        empresa.generarFactura(1,cliente1,detalle1);
        empresa.generarFactura(2,cliente2,detalle2);

        empresa.mostrarFacturas();
    }
}
