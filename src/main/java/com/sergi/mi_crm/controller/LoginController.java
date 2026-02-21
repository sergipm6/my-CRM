package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller; // Te faltaba esta
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final UsuarioService usuarioService;


    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // Nombre del archivo login.html
    }

    @PostMapping("/login")
    public String acceder(@RequestParam String email,
                          @RequestParam String password,
                          HttpSession session) {

        Usuario user = usuarioService.login(email, password);

        if (user != null) {
            session.setAttribute("usuarioLogueado", user);
            return "redirect:/pedidos";
        }

        return "redirect:/login?error=true";
    }

    @GetMapping("/logout")
    public String salir(HttpSession session) {
        session.invalidate(); // Cierra la sesión
        return "redirect:/login";
    }
}