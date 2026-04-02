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
    public String guardar(@ModelAttribute Pedido pedido, HttpSession session) {
        // 1. LIMPIEZA: Quitamos filas de productos que vengan vacías del formulario
        if (pedido.getDetalles() != null) {
            pedido.getDetalles().removeIf(d -> d.getProducto() == null || d.getProducto().getId() == null);
        }

        // 2. VALIDACIÓN: Si no hay productos seleccionados, abortamos
        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            return "redirect:/pedidos/nuevo?error=sin_productos";
        }

        // 3. ASIGNACIÓN DE USUARIO (Blindaje contra errores de sesión/base de datos)
        Usuario vendedor = (Usuario) session.getAttribute("usuarioLogueado");

        if (vendedor == null) {
            // Intentamos recuperar al administrador (ID 1) o al primer usuario disponible
            vendedor = usuarioService.findById(1L).orElseGet(() -> {
                List<Usuario> lista = usuarioService.findAll();
                if (lista.isEmpty()) {
                    throw new RuntimeException("No existen usuarios en la base de datos para asignar al pedido.");
                }
                return lista.get(0);
            });
        }
        pedido.setUsuario(vendedor);

        // 4. GUARDADO Y LÓGICA: Toda la validación de stock y cálculos se hace en el Service
        try {
            pedidoService.save(pedido);
        } catch (RuntimeException e) {
            // Si el Service lanza error de stock, podrías capturarlo aquí para mostrarlo en la UI
            return "redirect:/pedidos/nuevo?error=" + e.getMessage();
        }

        return "redirect:/pedidos";
    }

    //Ver detalle del pedido
    @GetMapping("/ver/{id}")
    public String verDetalle(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Optional<Pedido> pedidoOpt = pedidoService.findById(id);

        if (pedidoOpt.isEmpty()) {
            flash.addFlashAttribute("error", "El pedido #" + id + " ya no existe.");
            return "redirect:/pedidos/dashboard";
        }

        model.addAttribute("pedido", pedidoOpt.get());
        return "detalle-pedido";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        pedidoService.deleteById(id);
        return "redirect:/pedidos";
    }
}