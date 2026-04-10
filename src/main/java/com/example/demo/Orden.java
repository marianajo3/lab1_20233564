package com.example.demo;

import com.example.demo.entity.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Orden {

    private List<Dish> menu = new ArrayList<>();
    private List<Order> pedidos = new ArrayList<>();
    private int contadorId = 1;

    public Orden() {
        // platos precargados (OBLIGATORIO)
        menu.add(new Dish(1, "Ensalada", 10, 5, Platos.ENTRADA));
        menu.add(new Dish(2, "Sopa", 8, 4, Platos.ENTRADA));
        menu.add(new Dish(3, "Lomo Saltado", 25, 20, Platos.PLATO_PRINCIPAL));
        menu.add(new Dish(4, "Arroz con Pollo", 22, 18, Platos.PLATO_PRINCIPAL));
        menu.add(new Dish(5, "Gaseosa", 5, 2, Platos.BEBIDA));
        menu.add(new Dish(6, "Jugo", 6, 3, Platos.BEBIDA));
    }

    public List<Dish> getMenu() {
        return menu;
    }

    public List<Order> getPedidos() {
        return pedidos;
    }

    public Dish buscarDish(int id) {
        for (Dish d : menu) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    public Order crearPedido(String cliente, String tipoServicio, List<Integer> ids) {

        Order o = new Order();
        o.setId(contadorId++);
        o.setCliente(cliente);
        o.setTipoServicio(tipoServicio);

        int tiempo = 0;
        double total = 0;

        List<Dish> platos = new ArrayList<>();

        for (Integer id : ids) {
            Dish d = buscarDish(id);
            if (d != null) {
                platos.add(d);
                tiempo += d.getTiempo();
                total += d.getPrecio();
            }
        }

        o.setPlatos(platos);
        o.setTiempoTotal(tiempo);
        o.setTotal(total);

        pedidos.add(o);

        return o;
    }

    public Order buscarPedido(int id) {
        for (Order o : pedidos) {
            if (o.getId() == id) return o;
        }
        return null;
    }

    public void avanzarEstado(int id) {
        Order o = buscarPedido(id);

        if (o == null) return;

        switch (o.getEstado()) {
            case CREADO:
                o.setEstado(OrderStatus.EN_PREPARACION);
                break;
            case EN_PREPARACION:
                o.setEstado(OrderStatus.LISTO);
                break;
            case LISTO:
                o.setEstado(OrderStatus.ENTREGADO);
                break;
        }
    }
}