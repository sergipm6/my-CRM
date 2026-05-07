package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.*;
import com.sergi.mi_crm.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;
    private final ProductoService productoService;
    private final ClienteService clienteService;

    public PedidoController(PedidoService pedidoService, UsuarioService usuarioService,
                            ProductoService productoService, ClienteService clienteService) {
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
        this.productoService = productoService;
        this.clienteService = clienteService;
    }

    // LISTA DE PEDIDOS
    @GetMapping({"", "/"})
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.findAll());
        return "lista-pedidos";
    }

    // FORMULARIO NUEVO PEDIDO
    @GetMapping("/nuevo")
    public String mostrarFormularioPedido(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("clientes", clienteService.findAll());
        model.addAttribute("productos", productoService.findAll());
        return "form-pedido";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pedido pedido, HttpSession session, RedirectAttributes flash) {
        limpiarYValidarPedido(pedido);

        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            flash.addFlashAttribute("error", "No puedes crear un pedido sin productos.");
            return "redirect:/pedidos/nuevo";
        }

        Usuario vendedor = obtenerVendedor(session);
        pedido.setUsuario(vendedor);

        try {
            pedidoService.save(pedido);
            flash.addFlashAttribute("success", "Pedido guardado correctamente.");
        } catch (Exception e) {
            // Enviamos un mensaje genérico para evitar el error de Tomcat
            flash.addFlashAttribute("error", "Error de base de datos: Asegúrese de que el usuario y cliente son válidos.");
            return "redirect:/pedidos/nuevo";
        }

        return "redirect:/pedidos";
    }

    // --- MÉTODOS DE EDICIÓN AÑADIDOS ---

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Optional<Pedido> pedidoOpt = pedidoService.findById(id);

        if (pedidoOpt.isEmpty()) {
            flash.addFlashAttribute("error", "El pedido no existe.");
            return "redirect:/pedidos";
        }

        model.addAttribute("pedido", pedidoOpt.get());
        model.addAttribute("clientes", clienteService.findAll());
        model.addAttribute("productos", productoService.findAll());
        return "form-pedido"; // Reutilizamos el mismo formulario
    }

    @PostMapping("/editar/{id}")
    public String actualizarPedido(@PathVariable Long id, @ModelAttribute Pedido pedido,
                                   HttpSession session, RedirectAttributes flash) {
        pedido.setId(id);
        limpiarYValidarPedido(pedido);

        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            flash.addFlashAttribute("error", "El pedido debe tener al menos un producto.");
            return "redirect:/pedidos/editar/" + id;
        }

        Usuario vendedor = obtenerVendedor(session);
        pedido.setUsuario(vendedor);

        try {
            pedidoService.save(pedido);
            flash.addFlashAttribute("success", "Pedido actualizado.");
        } catch (Exception e) {
            flash.addFlashAttribute("error", "No se pudo actualizar el pedido. Error de integridad.");
            return "redirect:/pedidos/editar/" + id;
        }

        return "redirect:/pedidos";
    }


    @GetMapping("/ver/{id}")
    public String verDetalle(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Optional<Pedido> pedidoOpt = pedidoService.findById(id);

        if (pedidoOpt.isEmpty()) {
            flash.addFlashAttribute("error", "El pedido #" + id + " ya no existe.");
            return "redirect:/pedidos";
        }

        model.addAttribute("pedido", pedidoOpt.get());
        return "detalle-pedido";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        pedidoService.deleteById(id);
        return "redirect:/pedidos";
    }


    private void limpiarYValidarPedido(Pedido pedido) {
        if (pedido.getDetalles() != null) {
            pedido.getDetalles().removeIf(d -> d.getProducto() == null || d.getProducto().getId() == null);
            // Vincular cada detalle con el pedido (importante para JPA)
            pedido.getDetalles().forEach(detalle -> detalle.setPedido(pedido));
        }
    }

    private Usuario obtenerVendedor(HttpSession session) {
        Usuario vendedor = (Usuario) session.getAttribute("usuarioLogueado");
        if (vendedor == null) {
            vendedor = usuarioService.findById(1L).orElseGet(() -> usuarioService.findAll().get(0));
        }
        return vendedor;
    }
}