package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.*;
import com.sergi.mi_crm.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.sergi.mi_crm.repository.PedidoRepository;

import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;
    private final ProductoService productoService;
    private final ClienteService clienteService;
    private final PedidoRepository pedidoRepository;

    public PedidoController(PedidoService pedidoService, UsuarioService usuarioService,
                            ProductoService productoService, ClienteService clienteService, PedidoRepository pedidoRepository) {
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
        this.productoService = productoService;
        this.clienteService = clienteService;
        this.pedidoRepository = pedidoRepository;

    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.findAll());
        return "lista-pedidos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioPedido(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("clientes", clienteService.findAll());
        model.addAttribute("productos", productoService.findAll());
        return "form-pedido";
    }

    public void save(Pedido pedido) {
        if (pedido.getDetalles() != null && !pedido.getDetalles().isEmpty()) {
            double subtotal = 0;

            for (var detalle : pedido.getDetalles()) {
                // 1. CARGAMOS EL PRODUCTO DE LA BD USANDO EL ID QUE VIENE DEL FORMULARIO
                Long productoId = detalle.getProducto().getId();
                Producto prodReal = productoService.findById(productoId)
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + productoId));

                // 2. AHORA SÍ TENEMOS EL STOCK REAL Y EL NOMBRE
                System.out.println("Validando producto: " + prodReal.getNombre() + " | Stock: " + prodReal.getStock());

                if (prodReal.getStock() < detalle.getCantidad()) {
                    throw new RuntimeException("No hay suficiente stock para: " + prodReal.getNombre()
                            + " (Disponible: " + prodReal.getStock() + ")");
                }

                // 3. ACTUALIZAMOS
                prodReal.setStock(prodReal.getStock() - detalle.getCantidad());
                productoService.save(prodReal); // Guardamos el nuevo stock

                detalle.setPrecioUnitario(prodReal.getPrecio());
                detalle.setPedido(pedido);
                subtotal += (detalle.getPrecioUnitario() * detalle.getCantidad());
            }

            double dto = (pedido.getDescuentoPorcentaje() != null) ? pedido.getDescuentoPorcentaje() : 0;
            pedido.setTotal(subtotal * (1 - (dto / 100)));
        } else {
            pedido.setTotal(0.0);
        }

        if (pedido.getFecha() == null) {
            pedido.setFecha(java.time.LocalDate.now());
        }

        pedidoRepository.save(pedido);
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        pedidoService.deleteById(id);
        return "redirect:/pedidos";
    }
}