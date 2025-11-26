package com.infotec.dreams.clases;

public class LineaVenta {
    private Producto producto;
    private int cantidad;
    private double precio;

    public LineaVenta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = producto.getPrecio() * cantidad;
    }

    public double getPrecio() { return precio; }
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
}