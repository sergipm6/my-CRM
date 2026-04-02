package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.RolNombre;
import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.service.UsuarioService;
import com.zaxxer.hikari.util.ConcurrentBag;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioService usuarioService, PasswordEncoder passwordEncoder) {
        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
    }

    // --- MÉTODOS PARA EL HTML ---

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", RolNombre.values());
        return "form-usuario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        usuarioService.registrarUsuario(usuario);
        return "redirect:/usuarios/lista";
    }


    @GetMapping("/api")
    @ResponseBody
    public List<Usuario> getAll() {
        return usuarioService.findAll();
    }

    @GetMapping("/lista")
    public String listarUsuarios(Model model, HttpSession session) {
        Usuario logueado = (Usuario) session.getAttribute("usuarioLogueado");

        if (logueado == null || !logueado.getRol().name().equals("ROLE_ADMIN")) {
            return "redirect:/dashboard";
        }

        model.addAttribute("usuarios", usuarioService.findAll());
        return "lista-usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioService.deleteById(id);
        return "redirect:/usuarios/lista";
    }
}