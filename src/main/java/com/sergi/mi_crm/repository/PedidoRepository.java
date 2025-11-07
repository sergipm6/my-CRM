package com.sergi.mi_crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sergi.mi_crm.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
