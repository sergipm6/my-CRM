package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final UsuarioService usuarioService;

    private final PasswordEncoder passwordEncoder;

    public LoginController(UsuarioService usuarioService, PasswordEncoder passwordEncoder) {
        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // Nombre del archivo login.html
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String email,
                                @RequestParam String password,
                                HttpSession session,
                                Model model) {


        Usuario usuario = usuarioService.autenticar(email, password);
        System.out.println(usuario);

        if (usuario != null) {
            // Guardamos el usuario en la sesión para que la Navbar lo reconozca
            session.setAttribute("usuarioLogueado", usuario);
            System.out.println(session.getAttribute("usuarioLogueado"));
            return "redirect:/home";
        } else {
            // Si falla, volvemos al login con un mensaje de error
            model.addAttribute("error", "Email o contraseña incorrectos");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate(); // Destruye la sesión actual
        return "redirect:/login?logout";
    }
}