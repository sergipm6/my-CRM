package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.service.ClienteService;
import com.sergi.mi_crm.model.Cliente;
import org.springframework.stereotype.Controller; // Usa Controller, no RestController
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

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

    @GetMapping("/editar/{id}")
    public String showEditar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Optional<Cliente> clienteOpt = clienteService.findById(id);

        if (clienteOpt.isPresent()) {
            model.addAttribute("cliente", clienteOpt.get()); // Mandamos el objeto Cliente, NO el Optional
            return "form-cliente";
        } else {
            flash.addFlashAttribute("error", "El cliente no existe");
            return "redirect:/clientes";
        }
    }

    @PostMapping("/editar/{id}")
    public String editarCliente(@PathVariable Long id, @ModelAttribute("cliente") Cliente clienteActualizado) {

        clienteActualizado.setId(id);
        clienteService.save(clienteActualizado);

        return "redirect:/lista-clientes";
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