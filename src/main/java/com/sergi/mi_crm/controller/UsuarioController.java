package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.RolNombre;
import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;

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
        // El service registrarUsuario ya debería encargarse de encriptar
        usuarioService.registrarUsuario(usuario);
        return "redirect:/usuarios/lista";
    }

    // --- MÉTODOS DE EDICIÓN ---

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, HttpSession session, RedirectAttributes flash) {
        // Seguridad: Solo admin puede editar
        Usuario logueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (logueado == null || !logueado.getRol().name().equals("ROLE_ADMIN")) {
            return "redirect:/dashboard";
        }

        Optional<Usuario> usuarioOpt = usuarioService.findById(id);
        if (usuarioOpt.isEmpty()) {
            flash.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuarios/lista";
        }

        model.addAttribute("usuario", usuarioOpt.get());
        model.addAttribute("roles", RolNombre.values());
        return "form-usuario";
    }

    @PostMapping("/editar/{id}")
    public String actualizarUsuario(@PathVariable Long id, @ModelAttribute Usuario usuarioForm, RedirectAttributes flash) {
        return usuarioService.findById(id).map(usuarioExistente -> {

            usuarioExistente.setNombre(usuarioForm.getNombre());
            usuarioExistente.setEmail(usuarioForm.getEmail());
            usuarioExistente.setRol(usuarioForm.getRol());

            // Lógica de contraseña: solo se cambia si el usuario escribió algo nuevo
            if (usuarioForm.getPassword() != null && !usuarioForm.getPassword().isEmpty()) {
                usuarioExistente.setPassword(passwordEncoder.encode(usuarioForm.getPassword()));
            }

            usuarioService.save(usuarioExistente);
            flash.addFlashAttribute("mensaje", "Usuario actualizado correctamente");
            return "redirect:/usuarios/lista";

        }).orElse("redirect:/usuarios/lista");
    }

    // --- RESTO DE MÉTODOS ---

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

    @GetMapping("/api")
    @ResponseBody
    public List<Usuario> getAll() {
        return usuarioService.findAll();
    }
}