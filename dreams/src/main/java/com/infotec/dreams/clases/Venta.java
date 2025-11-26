package com.infotec.dreams.clases;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Venta {
    private int idVenta;
    private Date fecha;
    private Cliente cliente;
    private List<LineaVenta> lineas;

    public Venta(int idVenta, Cliente cliente) {
        this.idVenta = idVenta;
        this.fecha = new Date();
        this.cliente = cliente;
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(Producto producto, int cantidad) {
        if (producto.getStock() >= cantidad) {
            producto.reducirStock(cantidad);
            lineas.add(new LineaVenta(producto, cantidad));
        } else {
            System.out.println("Stock insuficiente para el producto: " + producto.getNombre());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaVenta linea : lineas) {
            total += linea.getPrecio();
        }
        return total;
    }

    public void imprimirVenta() {
        System.out.println("Venta #" + idVenta + " - Cliente: " + cliente.getNombre());
        for (LineaVenta linea : lineas) {
            System.out.println("- " + linea.getProducto().getNombre() + " x" + linea.getCantidad() + " = $" + linea.getPrecio());
        }
        System.out.println("Total: $" + calcularTotal());
    }
}
