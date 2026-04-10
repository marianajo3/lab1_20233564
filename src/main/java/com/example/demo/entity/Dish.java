package com.example.demo.entity;

public class Dish {

    private int id;
    private String nombre;
    private double precio;
    private int tiempo;
    private Platos tipo;

    public Dish(int id, String nombre, double precio, int tiempo, Platos tipo) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.tiempo = tiempo;
        this.tipo = tipo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getTiempo() { return tiempo; }
    public Platos getTipo() { return tipo; }
}