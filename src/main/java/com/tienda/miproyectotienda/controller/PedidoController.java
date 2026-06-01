package com.tienda.miproyectotienda.controller;

import com.tienda.miproyectotienda.model.Pedido;
import com.tienda.miproyectotienda.model.Usuario;
import com.tienda.miproyectotienda.service.PedidoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping("/pedido/crear")
    public String crearPedido(
            @RequestParam String itemsJson,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/login";
        }

        try {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> items = new com.fasterxml.jackson.databind.ObjectMapper()
                    .readValue(itemsJson, List.class);

            if (items.isEmpty()) {
                redirectAttributes.addFlashAttribute("mensajeError", "El carrito está vacío.");
                return "redirect:/";
            }

            Pedido pedido = pedidoService.crearPedido(usuario, items);
            redirectAttributes.addFlashAttribute("mensajeExito",
                    "Pedido #" + pedido.getId() + " creado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError",
                    "Error al crear el pedido: " + e.getMessage());
        }

        return "redirect:/mis-pedidos";
    }

    @GetMapping("/mis-pedidos")
    public String misPedidos(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/login";
        }

        List<Pedido> pedidos = pedidoService.obtenerPorUsuario(usuario.getId());
        model.addAttribute("pedidos", pedidos);
        return "mis-pedidos";
    }

    @GetMapping("/pedido/{id}")
    public String detallePedido(@PathVariable Long id, HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/login";
        }

        Pedido pedido = pedidoService.obtenerPorId(id);
        if (pedido == null || !pedido.getUsuario().getId().equals(usuario.getId())) {
            return "redirect:/mis-pedidos";
        }

        model.addAttribute("pedido", pedido);
        return "pedido-detalle";
    }
}
