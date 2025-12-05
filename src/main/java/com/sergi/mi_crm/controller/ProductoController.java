package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Producto;
import com.sergi.mi_crm.service.ProductoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }

    //Read (GET)
    @GetMapping
    public List<Producto> getAll(){
        return productoService.findAll();
    }

    @GetMapping
    public Optional<Producto> getProductoById(@PathVariable Long id){
        return productoService.findById(id);
    }

    //Create (POST)
    @PostMapping
    public Producto create(@RequestBody Producto producto){
        return productoService.save(producto);
    }

    //Update (UPDATE)
    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @RequestBody Producto datosNuevos){
        Producto existente = productoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado!"));

        //Actualizamos los campos necesarios
        existente.setNombre(datosNuevos.getNombre());
        existente.setStock(datosNuevos.getStock());
        existente.setPrecio(datosNuevos.getPrecio());

        return productoService.save(existente);
    }

    //Delete (DELETE)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        productoService.deleteById(id);
    }

}
