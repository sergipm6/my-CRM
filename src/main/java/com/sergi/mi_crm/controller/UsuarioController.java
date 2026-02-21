package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // --- MÉTODOS PARA EL HTML ---

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "form-usuario"; // Busca el archivo en templates/form-usuario.html
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {

        usuarioService.registrarUsuario(usuario);
        return "redirect:/usuarios/nuevo";
    }


    @GetMapping("/api")
    @ResponseBody
    public List<Usuario> getAll() {
        return usuarioService.findAll();
    }

    @GetMapping("/lista")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.findAll());
        return "lista-usuarios"; // Nombre del nuevo HTML
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioService.deleteById(id);
        return "redirect:/usuarios/lista";
    }
}