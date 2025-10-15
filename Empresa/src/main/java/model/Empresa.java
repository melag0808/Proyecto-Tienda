package model;
import java.util.ArrayList;
import java.util.Optional;

public class Empresa {
    private String nombre;
    private String nit;
    private String direccion;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Factura> listaFacturas;

    public Empresa(String nombre, String nit, String direccion) {
        if (nombre == null || nombre.isEmpty() || nit == null || nit.isEmpty()) {
            throw new IllegalArgumentException("no hay nombre ni nit de la empresa");
        }
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        listaClientes = new ArrayList<Cliente>();
        listaProductos = new ArrayList<Producto>();
        listaFacturas = new ArrayList<Factura>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(ArrayList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }

    //CRUD cliente
    public Optional<Cliente> buscarCliente(String cedula){
        return listaClientes.stream().filter(cliente -> cliente.getCedula().equals(cedula)).findFirst();
    }

    public String ingresarCliente(Cliente cliente) {
        Optional<Cliente> existente = buscarCliente(cliente.getCedula());
        if (existente.isPresent()) {
            return "El cliente ya existe";
        } else {
            listaClientes.add(cliente);
            return "Cliente ingresado correctamente";
        }
    }


    public String actualizarCliente(String nuevoNombre, String cedulaActual, String nuevaDireccion) {
        Optional<Cliente> clienteEncontrado = buscarCliente(cedulaActual);
        if (clienteEncontrado.isPresent()) {
            Cliente cliente = clienteEncontrado.get();
            cliente.setNombre(nuevoNombre);
            cliente.setDireccion(nuevaDireccion);
            return "Cliente actualizado con éxito";
        } else {
            return "Cliente no encontrado";
        }
    }
    public String eliminarCliente(String cedula) {
        Optional<Cliente> clienteEncontrado = buscarCliente(cedula);
        if (clienteEncontrado.isPresent()) {
            listaClientes.remove(clienteEncontrado.get());
            return "Cliente eliminado correctamente";
        } else {
            return "Cliente no encontrado";
        }
    }
    // CRUD producto

    public String ingresarProducto(Producto producto) {
        Optional<Producto> existente = buscarProducto(producto.getCodigo());
        if (existente.isPresent()) {
            return "El producto ya existe";
        } else {
            listaProductos.add(producto);
            return "Producto ingresado correctamente";
        }
    }

    public Optional<Producto> buscarProducto(String codigo) {
        for (Producto producto : listaProductos) {
            if (producto.getCodigo().equals(codigo)) {
                return Optional.of(producto);
            }
        }
        return Optional.empty();
    }

    public String actualizarProducto(String codigo, String nuevoNombre, double nuevoPrecio) {
        Optional<Producto> productoEncontrado = buscarProducto(codigo);
        if (productoEncontrado.isPresent()) {
            Producto producto = productoEncontrado.get();
            producto.setNombre(nuevoNombre);
            producto.setPrecioUnitario(nuevoPrecio);
            return "Producto actualizado con éxito";
        } else {
            return "Producto no encontrado";
        }
    }

    public String eliminarProducto(String codigo) {
        Optional<Producto> productoEncontrado = buscarProducto(codigo);
        if (productoEncontrado.isPresent()) {
            listaProductos.remove(productoEncontrado.get());
            return "Producto eliminado correctamente";
        } else {
            return "Producto no encontrado";
        }
    }
    // CRUD factura

    public String generarFactura(int numero, Cliente cliente, ArrayList<DetalleFactura> detalles) {
        for (Factura factura : listaFacturas) {
            if (factura.getNumero() == numero) {
                return "Ya existe una factura con ese número";
            }
        }
        Factura factura = new Factura(numero, java.time.LocalDate.now(), cliente);

        for (DetalleFactura detalle : detalles) {
            factura.agregarDetalle(detalle.getProducto(), detalle.getCantidadComprada());
        }
        factura.calcularTotal();
        listaFacturas.add(factura);

        return "Factura generada correctamente. Total: $" + factura.getTotal();
    }

    public Factura buscarFactura(int numero) {
        for (Factura f : listaFacturas) {
            if (f.getNumero() == numero) {
                return f;
            }
        }
        return null;
    }
    public void mostrarFacturas() {
        if (listaFacturas.isEmpty()) {
            System.out.println("No hay facturas registradas.");
        } else {
            for (Factura f : listaFacturas) {
                f.mostrarFactura();
                System.out.println();
            }
        }
    }



}
