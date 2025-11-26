package com.infotec.dreams.clases;

public class Cliente {
    private int idCliente;
    private String nombre;
    private String correo;

    public Cliente(int idCliente, String nombre, String correo) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.correo = correo;
    }

    public int getIdCliente() { return idCliente; }
    public String getNombre() { return nombre; }
}
