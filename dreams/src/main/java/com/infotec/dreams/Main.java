package com.infotec.dreams;

import com.infotec.dreams.clases.Categoria;
import com.infotec.dreams.clases.Cliente;
import com.infotec.dreams.clases.Producto;
import com.infotec.dreams.clases.Venta;

/**
 * Dream sa cv
 */
public class Main {
       public static void main(String[] args) {
        Categoria catElectro = new Categoria(1, "Electrónica");
        Producto prodTv = new Producto(101, "Smart TV", "50 pulgadas", 8000.0, 10, catElectro);
        Producto prodCel = new Producto(102, "Smartphone", "Android", 5000.0, 5, catElectro);

        Cliente cliente1 = new Cliente(1, "Luis Pérez", "luis@example.com");

        Venta venta1 = new Venta(1, cliente1);
        venta1.agregarLinea(prodTv, 2);
        venta1.agregarLinea(prodCel, 1);
        venta1.agregarLinea(prodCel, 10); // stock insuficiente

        venta1.imprimirVenta();
    }

}
