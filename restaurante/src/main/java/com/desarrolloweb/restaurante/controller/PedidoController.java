package com.desarrolloweb.restaurante.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.desarrolloweb.restaurante.model.entity.Pedido;
import com.desarrolloweb.restaurante.model.service.RestauranteServiceIface;

@Controller
@RequestMapping("/restaurante")
@SessionAttributes("pedido")
public class PedidoController {

    private final RestauranteServiceIface restauranteService;

    public PedidoController(RestauranteServiceIface restauranteService) {
        this.restauranteService = restauranteService;
    }


    @GetMapping("/nuevopedido")
    public String nuevoPedidoForm(Model model) {
        model.addAttribute("fecha_hoy", LocalDate.now());
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("platos", restauranteService.listarPlatosDisponibles());
        return "pedido/nuevo_pedido";
    }

    @PostMapping("/guardar")
    public String guardarPedido(Pedido pedido, RedirectAttributes redirectAttributes) {
        try {
            restauranteService.registrarPedido(pedido);
            redirectAttributes.addFlashAttribute("mensaje", "Pedido registrado exitosamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/restaurante/pedidos";
    }

    @GetMapping("/pedidos")
    public String listarPedidos(Model model) {
        model.addAttribute("titulo", "Listado de pedidos");
        model.addAttribute("pedidos", restauranteService.listarPedidos());
        return "pedido/listado_pedidos";
    }


    @GetMapping("/eliminar/{id}")
    public String eliminarPedido(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        restauranteService.eliminarPedido(id);
        redirectAttributes.addFlashAttribute("mensaje", "Pedido eliminado exitosamente");
        return "redirect:/restaurante/pedidos";
    }

}