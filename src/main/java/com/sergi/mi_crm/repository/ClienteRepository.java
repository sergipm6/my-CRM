package com.sergi.mi_crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sergi.mi_crm.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
