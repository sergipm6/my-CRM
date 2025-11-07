package com.sergi.mi_crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sergi.mi_crm.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}