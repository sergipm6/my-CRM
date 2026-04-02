package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Cliente;
import com.sergi.mi_crm.model.Pedido;
import com.sergi.mi_crm.model.Producto;
import com.sergi.mi_crm.service.ClienteService; // Importante añadir este
import com.sergi.mi_crm.service.PedidoService;
import com.sergi.mi_crm.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class MainController {


    private final PedidoService pedidoService;
    private final ClienteService clienteService;
    private final ProductoService productoService;


    public MainController(PedidoService pedidoService, ClienteService clienteService, ProductoService productoService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
        this.productoService = productoService;
    }


    @GetMapping("home")
    public String index() {
        return "index";
    }


    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {


        List<Pedido> pedidos = pedidoService.findAll();
        List<Cliente> clientes = clienteService.findAll();



        double totalVentas = pedidos.stream().mapToDouble(Pedido::getTotal).sum();
        long pedidosPendientes = pedidos.stream()
                .filter(p -> "PENDIENTE".equalsIgnoreCase(p.getEstado()))
                .count();

        model.addAttribute("totalVentas", totalVentas);
        model.addAttribute("pedidosPendientes", pedidosPendientes);
        model.addAttribute("totalClientes", clientes.size());

        // Lista para la tabla (los 5 más recientes)
        int fin = Math.min(pedidos.size(), 5);
        model.addAttribute("ultimosPedidos", pedidos.subList(0, fin));
        long pagados = pedidos.stream().filter(p -> "PAGADO".equalsIgnoreCase(p.getEstado())).count();
        long pendientes = pedidos.stream().filter(p -> "PENDIENTE".equalsIgnoreCase(p.getEstado())).count();

        model.addAttribute("cntPagados", pagados);
        model.addAttribute("cntPendientes", pendientes);

        // Opcional: Productos con poco stock (menos de 5)
        List<Producto> stockBajo = productoService.findAll().stream()
                .filter(prod -> prod.getStock() <= 5)
                .limit(3) // Solo mostramos los 3 más urgentes
                .collect(Collectors.toList());
        model.addAttribute("stockCritico", stockBajo);

        return "dashboard";
    }
}