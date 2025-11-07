package com.sergi.mi_crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sergi.mi_crm.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
