package com.sergi.mi_crm.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class SecurityInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();


        if (session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("/login");
            return false; // Detiene la ejecución
        }

        return true; // Continúa hacia el controlador
    }
}