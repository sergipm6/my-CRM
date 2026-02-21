package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.service.ClienteService;
import com.sergi.mi_crm.model.Cliente;
import org.springframework.stereotype.Controller; // Usa Controller, no RestController
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // --- MÉTODOS PARA LA WEB (HTML) ---

    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteService.findAll());
        return "lista-clientes"; // Busca lista-clientes.html
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "form-cliente"; // Busca form-cliente.html
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        clienteService.save(cliente);
        return "redirect:/clientes"; // Redirige a la lista
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        clienteService.deleteById(id);
        return "redirect:/clientes";
    }


    @GetMapping("/api/json")
    @ResponseBody // 2. Esto hace que este método se comporte como un RestController
    public List<Cliente> getAllClientesJson() {
        return clienteService.findAll();
    }
}