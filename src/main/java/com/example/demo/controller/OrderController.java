package com.example.demo.controller;
import com.example.demo.entity.Order;
import com.example.demo.Orden;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final Orden service;

    public OrderController(Orden service) {
        this.service = service;
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("menu", service.getMenu());
        return "orders/formulario_pedido";
    }

    @PostMapping("/create")
    public String create(
            @RequestParam String cliente,
            @RequestParam String tipoServicio,
            @RequestParam(required = false) List<Integer> dishIds,
            Model model
    ) {

        if (cliente.isEmpty()) {
            model.addAttribute("error", "Ingrese nombre");
            model.addAttribute("menu", service.getMenu());
            return "orders/formulario_pedido";
        }

        if (dishIds == null || dishIds.isEmpty()) {
            model.addAttribute("error", "Seleccione al menos un plato");
            model.addAttribute("menu", service.getMenu());
            return "orders/formulario_pedido";
        }

        Order o = service.crearPedido(cliente, tipoServicio, dishIds);

        return "redirect:/orders/summary/" + o.getId();
    }

    @GetMapping("/summary/{id}")
    public String summary(@PathVariable int id, Model model) {
        model.addAttribute("order", service.buscarPedido(id));
        return "/orders/resumen_pedidos";
    }

    @PostMapping("/advance/{id}")
    public String avanzar(@PathVariable int id) {
        service.avanzarEstado(id);
        return "redirect:/orders/history/" + id;
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("orders", service.getPedidos());
        return "/orders/historial_pedidos";
    }
}