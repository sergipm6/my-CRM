package com.sergi.mi_crm.service;

import com.sergi.mi_crm.model.RolNombre;
import com.sergi.mi_crm.repository.UsuarioRepository;
import com.sergi.mi_crm.model.Usuario;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    public final UsuarioRepository usuarioRepository;

    public final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,  PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public Usuario autenticar(String email, String password) {
        Usuario usuario = usuarioRepository.findByEmail(email);
       if (usuario != null && passwordEncoder.matches(password, usuario.getPassword())) {
           return usuario;
       }
        return null;
    }


    public Usuario login(String email, String password) {
        return usuarioRepository.findAll().stream()
                .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    public Usuario registrarUsuario(Usuario usuario) {
        // Lógica: Si es el primer usuario del sistema, hacerlo ADMIN, si no, USER
        if (usuarioRepository.count() == 0) {
            usuario.setRol(RolNombre.ROLE_ADMIN);
        } else if (usuario.getRol() == null) {
            usuario.setRol(RolNombre.ROLE_USER);
        }
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> findById(Long id){
        return usuarioRepository.findById(id);
    }

    public Usuario save(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public void deleteById(Long id){
        usuarioRepository.deleteById(id);
    }
}