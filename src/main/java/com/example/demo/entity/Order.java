package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int id;
    private String cliente;
    private String tipoServicio;
    private List<Dish> platos = new ArrayList<>();
    private OrderStatus estado = OrderStatus.CREADO;

    private int tiempoTotal;
    private double total;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    public List<Dish> getPlatos() { return platos; }
    public void setPlatos(List<Dish> platos) { this.platos = platos; }

    public OrderStatus getEstado() { return estado; }
    public void setEstado(OrderStatus estado) { this.estado = estado; }

    public int getTiempoTotal() { return tiempoTotal; }
    public void setTiempoTotal(int tiempoTotal) { this.tiempoTotal = tiempoTotal; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}