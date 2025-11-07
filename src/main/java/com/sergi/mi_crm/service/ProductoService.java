package com.sergi.mi_crm.service;

import com.sergi.mi_crm.repository.ProductoRepository;
import com.sergi.mi_crm.model.Producto;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository){
        this.productoRepository = productoRepository;
    }

    public List<Producto> findAll(){
        return productoRepository.findAll();
    }

    public Optional<Producto> findById(Long id){
        return productoRepository.findById(id);
    }

    public Producto save(Producto producto){
        return productoRepository.save(producto);
    }

    public void deleteById(Long id){
        productoRepository.deleteById(id);
    }
}
